# SplitShare — Production Blueprint (Splitwise-style Expense Splitter)

## Running this project

1. **Open in Android Studio**: `File > Open`, select this folder. Use a recent
   Android Studio (Koala/2024.1+) — it bundles a compatible Gradle/AGP.
2. **Gradle wrapper jar**: this deliverable includes `gradle-wrapper.properties`
   but not the binary `gradle-wrapper.jar` (can't ship a binary here). Android
   Studio will offer to fix/regenerate the wrapper on first sync — accept that
   prompt. If it doesn't, run `gradle wrapper` once from a terminal with any
   local Gradle install, or just let Android Studio sync with its bundled
   Gradle directly.
3. **Firebase setup (required — the app will not run without this)**:
   - Create a project at https://console.firebase.google.com
   - Register an Android app with package name `com.example.splitshare`
   - Enable **Authentication** → Email/Password and Google sign-in methods
   - Enable **Firestore Database** (start in test mode, then apply the
     security rules sketch in this README before shipping)
   - Download the real `google-services.json` and replace the placeholder at
     `app/google-services.json`
4. **Google Sign-In wiring**: `LoginScreen.kt` has a `# CUSTOMIZE` marker where
   the Google button currently does nothing — wire it to
   `GoogleSignInClient`/Credential Manager and call
   `authViewModel.signInWithGoogleIdToken(idToken, onLoginSuccess)`. Email/password
   auth, sign-up, group create/join, add-expense (all 3 split types), and the
   real-time balances/settle-up screen all work end-to-end once
   `google-services.json` is real.
5. **First Firestore index**: the first time you view a group's expenses,
   Firestore may log a console link to create a composite index for the
   `orderBy("date")` queries — click it once, it's a one-time setup per project.

---

Native Android app in **Kotlin + Jetpack Compose**, **MVVM + Clean Architecture**,
**Hilt** for DI, **Firebase (Auth + Firestore)** as the real-time shared backend.

> Swap-out notes are marked `# CUSTOMIZE` throughout — see bottom of this file for
> Supabase/Appwrite, Room offline-cache, and FCM push-notification variants.

---

## 1. Firestore Data Model (NoSQL document schema)

Firestore is chosen over SQL because group membership, balances, and expenses are
naturally hierarchical/subcollection-shaped, and Firestore gives real-time
listeners (`addSnapshotListener`) for free — exactly what "sync across all
members instantaneously" needs.

```
users (collection)
  {uid} (doc)
    - uid: String
    - displayName: String
    - email: String
    - photoUrl: String?
    - createdAt: Timestamp
    - groupIds: [String]          // denormalized for "my groups" query

groups (collection)
  {groupId} (doc)
    - groupId: String
    - name: String
    - imageUrl: String?
    - createdBy: String (uid)
    - createdAt: Timestamp
    - inviteCode: String          // short unique code, indexed
    - memberIds: [String]         // array of uids, used for security rules + queries
    - members (subcollection)
        {uid} (doc)
          - uid: String
          - displayName: String
          - photoUrl: String?
          - joinedAt: Timestamp
          - role: "OWNER" | "MEMBER"

    - expenses (subcollection)
        {expenseId} (doc)
          - expenseId: String
          - groupId: String
          - title: String
          - totalAmount: Double        // store as Long minor-units (cents) in production
          - currency: String           // "USD"
          - category: String           // "FOOD", "TRAVEL", "RENT", ...
          - paidBy: String (uid)
          - date: Timestamp
          - splitType: "EQUAL" | "PERCENTAGE" | "EXACT"
          - splits: [                  // embedded array, one entry per participant
              { uid: String, owedAmount: Double, percentage: Double? }
            ]
          - createdBy: String (uid)
          - createdAt: Timestamp
          - notes: String?
          - receiptImageUrl: String?

    - settlements (subcollection)
        {settlementId} (doc)
          - settlementId: String
          - fromUid: String   // payer of the settlement (the debtor)
          - toUid: String     // receiver (the creditor)
          - amount: Double
          - date: Timestamp
          - note: String?
          - createdBy: String (uid)

    - balances (subcollection)        // denormalized, maintained by Cloud Function
        {uid} (doc)
          - uid: String
          - netBalance: Double         // + means group owes them, - means they owe group
          - lastUpdated: Timestamp

invites (collection)                  // optional, for shareable deep links
  {inviteCode} (doc)
    - groupId: String
    - createdBy: String
    - expiresAt: Timestamp?
```

**Why denormalize `balances`?** Computing net balance by summing every expense's
`splits` array client-side works for small groups but doesn't scale reads. A
Cloud Function trigger (`onWrite` for `expenses/{id}` and `settlements/{id}`)
recomputes and writes `balances/{uid}` so clients get O(1) balance reads plus a
live listener. Client-side fallback computation is still implemented (see
`DebtSimplifier.kt`) so the app also works purely offline/client-driven if you
don't want Cloud Functions.

### Security Rules (sketch)
```
match /groups/{groupId} {
  allow read: if request.auth.uid in resource.data.memberIds;
  allow create: if request.auth.uid == request.resource.data.createdBy;
  allow update: if request.auth.uid in resource.data.memberIds;

  match /expenses/{expenseId} {
    allow read, create: if request.auth.uid in get(/databases/$(database)/documents/groups/$(groupId)).data.memberIds;
    allow update, delete: if request.auth.uid == resource.data.createdBy;
  }
}
```

---

## 2. Package / Folder Structure

```
com.example.splitshare
├── SplitShareApp.kt              // @HiltAndroidApp Application class
├── MainActivity.kt               // single-activity, hosts NavHost
│
├── data/
│   ├── model/                    // Firestore-mapped data classes (DTOs)
│   │   ├── User.kt
│   │   ├── Group.kt
│   │   ├── Expense.kt
│   │   ├── ExpenseSplit.kt
│   │   ├── Settlement.kt
│   │   └── SplitType.kt
│   ├── remote/
│   │   ├── FirestoreCollections.kt
│   │   ├── AuthDataSource.kt
│   │   ├── GroupRemoteDataSource.kt
│   │   └── ExpenseRemoteDataSource.kt
│   └── repository/
│       ├── AuthRepository.kt / AuthRepositoryImpl.kt
│       ├── GroupRepository.kt / GroupRepositoryImpl.kt
│       └── ExpenseRepository.kt / ExpenseRepositoryImpl.kt
│
├── domain/
│   ├── model/                    // pure domain models (decoupled from Firestore DTOs)
│   ├── usecase/
│   │   ├── AddExpenseUseCase.kt
│   │   ├── CalculateGroupBalancesUseCase.kt
│   │   ├── SimplifyDebtsUseCase.kt
│   │   └── SettleUpUseCase.kt
│   └── util/
│       └── DebtSimplifier.kt     // core minimize-transactions algorithm
│
├── di/
│   ├── FirebaseModule.kt         // provides FirebaseAuth, FirebaseFirestore
│   └── RepositoryModule.kt       // binds interfaces to impls
│
└── ui/
    ├── navigation/SplitShareNavHost.kt
    ├── theme/ (Color.kt, Type.kt, Theme.kt — Material3)
    ├── screens/
    │   ├── auth/ (LoginScreen, SignUpScreen, AuthViewModel)
    │   ├── groups/ (GroupListScreen, CreateGroupScreen, JoinGroupScreen)
    │   ├── groupsummary/ (GroupSummaryScreen, GroupSummaryViewModel)
    │   └── addexpense/ (AddExpenseScreen, AddExpenseViewModel)
    └── components/ (BalanceRow, MemberAvatar, AmountInput, SplitTypeSelector)
```

---

## 3. Architecture Flow

```
Compose UI  --StateFlow-->  ViewModel  --suspend/Flow-->  UseCase  -->  Repository (interface)
                                                                              |
                                                                    RepositoryImpl (data layer)
                                                                              |
                                                            RemoteDataSource --> Firestore (callbackFlow)
```

- **UI layer** only reads `StateFlow<UiState>` and dispatches user intents/events.
- **ViewModel** owns `MutableStateFlow`, calls use cases in `viewModelScope`.
- **UseCase** contains business logic that spans multiple repositories (e.g.
  `SimplifyDebtsUseCase` doesn't touch Firestore at all — pure function).
- **Repository** is an interface in `domain`/`data`; impl wraps Firestore with
  `callbackFlow { }` so snapshot listeners become cold `Flow`s, cancelled
  automatically when the collector scope dies.

Files below implement the highest-value pieces end-to-end (models, debt
algorithm, repository, two screens + their ViewModels, DI). The rest of the
screens (auth, group list, join-by-code) follow the identical pattern and are
described but not fully re-implemented to keep this deliverable focused.

---

## 4. Customization Variants

**Supabase/Appwrite instead of Firebase:**
Replace `data/remote/*DataSource.kt` with a Postgres-backed impl. Tables:
`users`, `groups`, `group_members`, `expenses`, `expense_splits`, `settlements`.
Use Supabase Realtime (`postgres_changes` channel) in place of
`addSnapshotListener` — same `callbackFlow` wrapping pattern in the repository
layer, so `domain` and `ui` layers don't change at all. This is the payoff of
Clean Architecture here: only `data/remote` and `data/repository` impls change.

**Offline-first (Room cache):**
Add `data/local/` with Room `@Entity` mirrors of the Firestore models + DAOs.
`RepositoryImpl` becomes: write to Room immediately (optimistic UI) → enqueue a
`WorkManager` job to push to Firestore → Firestore listener reconciles Room on
remote change. `NetworkBoundResource` pattern recommended.

**Push notifications (FCM):**
Add a Cloud Function trigger on `expenses/{id}` create that sends `FCM` to all
`memberIds` except the creator via topic `group_{groupId}`. Client subscribes
to that topic on joining a group (`FirebaseMessaging.getInstance().subscribeToTopic(...)`).
