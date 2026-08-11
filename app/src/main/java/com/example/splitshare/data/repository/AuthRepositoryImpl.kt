package com.example.splitshare.data.repository

import com.example.splitshare.data.model.User
import com.example.splitshare.data.remote.FirestoreCollections.USERS
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.userProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {

    override val isMockMode by lazy {
        try {
            auth.app.options.apiKey == "REPLACE_ME" || auth.app.options.apiKey.isBlank()
        } catch (e: Exception) {
            false
        }
    }


    private val mockUidState = MutableStateFlow<String?>(null)

    override val currentUserUid: String?
        get() = if (isMockMode) mockUidState.value else auth.currentUser?.uid

    override val currentUserDisplayName: String?
        get() = if (isMockMode) "Demo User" else auth.currentUser?.displayName

    override fun observeAuthState(): Flow<String?> = if (isMockMode) {
        mockUidState
    } else callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            trySend(firebaseAuth.currentUser?.uid)
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    override suspend fun signUp(
        email: String,
        password: String,
        displayName: String
    ): Result<String> = runCatching {
        if (isMockMode) {
            val uid = "mock-user-123"
            mockUidState.value = uid
            uid
        } else {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val uid = requireNotNull(result.user?.uid) { "Sign up failed: no uid returned" }

            // Set the Firebase Auth display name too, useful for Google-independent UI.
            result.user?.updateProfile(userProfileChangeRequest { this.displayName = displayName })?.await()

            val user = User(uid = uid, displayName = displayName, email = email)
            firestore.collection(USERS).document(uid).set(user).await()
            uid
        }
    }

    override suspend fun signIn(email: String, password: String): Result<String> = runCatching {
        if (isMockMode) {
            val uid = "mock-user-123"
            mockUidState.value = uid
            uid
        } else {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            requireNotNull(result.user?.uid) { "Sign in failed: no uid returned" }
        }
    }

    private var verificationId: String? = null

    override suspend fun sendOtp(phoneNumber: String, activity: android.app.Activity): Result<String?> = suspendCancellableCoroutine { continuation ->
        if (isMockMode) {
            verificationId = "mock-verification-id"
            continuation.resume(Result.success(null))
            return@suspendCancellableCoroutine
        }

        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                // Device automatically verified the code
                auth.signInWithCredential(credential)
                    .addOnSuccessListener { result ->
                        if (continuation.isActive) continuation.resume(Result.success(result.user?.uid))
                    }
                    .addOnFailureListener { e ->
                        if (continuation.isActive) continuation.resume(Result.failure(e))
                    }
            }

            override fun onVerificationFailed(e: com.google.firebase.FirebaseException) {
                android.util.Log.e("AuthRepository", "Verification failed: ${e.message}", e)
                if (continuation.isActive) continuation.resume(Result.failure(e))
            }

            override fun onCodeSent(id: String, token: PhoneAuthProvider.ForceResendingToken) {
                android.util.Log.d("AuthRepository", "Code sent: $id")
                verificationId = id
                if (continuation.isActive) continuation.resume(Result.success(null))
            }
        }

        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()
        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    override suspend fun verifyOtp(code: String): Result<String> = runCatching {
        if (isMockMode) {
            val uid = "mock-user-123"
            mockUidState.value = uid
            return@runCatching uid
        }

        val id = verificationId ?: error("No verification ID found. Send OTP first.")
        val credential = PhoneAuthProvider.getCredential(id, code)
        val result = auth.signInWithCredential(credential).await()
        result.user?.uid ?: error("OTP sign-in failed")
    }

    override suspend fun signInWithGoogle(idToken: String): Result<String> = runCatching {
        if (isMockMode) {
            val uid = "mock-user-123"
            mockUidState.value = uid
            uid
        } else {
            val credential = GoogleAuthProvider.getCredential(idToken, null)
            val result = auth.signInWithCredential(credential).await()
            val firebaseUser = requireNotNull(result.user) { "Google sign-in failed" }

            // Ensure a /users/{uid} profile doc exists (first-time Google sign-in).
            val userDoc = firestore.collection(USERS).document(firebaseUser.uid).get().await()
            if (!userDoc.exists()) {
                val user = User(
                    uid = firebaseUser.uid,
                    displayName = firebaseUser.displayName.orEmpty(),
                    email = firebaseUser.email.orEmpty(),
                    photoUrl = firebaseUser.photoUrl?.toString()
                )
                firestore.collection(USERS).document(firebaseUser.uid).set(user).await()
            }
            firebaseUser.uid
        }
    }

    override suspend fun signOut() {
        if (isMockMode) {
            mockUidState.value = null
        } else {
            auth.signOut()
        }
    }

    override suspend fun getUserProfile(uid: String): Result<User> = runCatching {
        if (isMockMode) {
            User(uid = uid, displayName = "Demo User", email = "demo@example.com")
        } else {
            val snapshot = firestore.collection(USERS).document(uid).get().await()
            snapshot.toObject(User::class.java) ?: error("User profile not found")
        }
    }

    override suspend fun updateProfile(displayName: String, photoUrl: String?): Result<Unit> =
        runCatching {
            if (isMockMode) {
                // No-op in mock mode
                Unit
            } else {
                val uid = requireNotNull(currentUserUid) { "Not signed in" }
                val updates = mutableMapOf<String, Any>("displayName" to displayName)
                photoUrl?.let { updates["photoUrl"] = it }
                firestore.collection(USERS).document(uid).update(updates).await()

                auth.currentUser?.updateProfile(
                    userProfileChangeRequest { this.displayName = displayName }
                )?.await()
            }
        }

    override fun observeAllUsers(): Flow<List<User>> = if (isMockMode) {
        flowOf(
            listOf(
                User(uid = "mock-user-123", displayName = "Demo User", email = "demo@example.com"),
                User(uid = "other-uid", displayName = "John Doe", email = "john@example.com"),
                User(uid = "jane-uid", displayName = "Jane Smith", email = "jane@example.com"),
                User(uid = "alice-uid", displayName = "Alice Brown", email = "alice@example.com"),
                User(uid = "bob-uid", displayName = "Bob Wilson", email = "bob@example.com")
            )
        )
    } else callbackFlow {
        val registration = firestore.collection(USERS)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snapshot?.toObjects(User::class.java) ?: emptyList())
            }
        awaitClose { registration.remove() }
    }
}
