package com.example.splitshare.ui.screens.addexpense;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ \u0010\u0013\u001a\u00020\u00142\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00170\u0016J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u000bJ\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020$J\u0016\u0010%\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bJ\u0016\u0010&\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bJ\u0006\u0010\'\u001a\u00020\u0014J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006*"}, d2 = {"Lcom/example/splitshare/ui/screens/addexpense/AddExpenseViewModel;", "Landroidx/lifecycle/ViewModel;", "expenseRepository", "Lcom/example/splitshare/data/repository/ExpenseRepository;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/example/splitshare/data/repository/ExpenseRepository;Lcom/google/firebase/auth/FirebaseAuth;Landroidx/lifecycle/SavedStateHandle;)V", "groupId", "", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/splitshare/ui/screens/addexpense/AddExpenseUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "initMembers", "", "members", "", "Lkotlin/Pair;", "onTitleChange", "value", "onAmountChange", "onCategoryChange", "Lcom/example/splitshare/data/model/ExpenseCategory;", "onPaidByChange", "uid", "onSplitTypeChange", "type", "Lcom/example/splitshare/data/model/SplitType;", "onMemberToggle", "included", "", "onExactAmountChange", "onPercentageChange", "saveExpense", "setError", "message", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class AddExpenseViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.ExpenseRepository expenseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String groupId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.splitshare.ui.screens.addexpense.AddExpenseUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.splitshare.ui.screens.addexpense.AddExpenseUiState> uiState = null;
    
    @javax.inject.Inject()
    public AddExpenseViewModel(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.ExpenseRepository expenseRepository, @org.jetbrains.annotations.NotNull()
    com.google.firebase.auth.FirebaseAuth auth, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.splitshare.ui.screens.addexpense.AddExpenseUiState> getUiState() {
        return null;
    }
    
    /**
     * Called once the host screen resolves group members (name/uid list).
     */
    public final void initMembers(@org.jetbrains.annotations.NotNull()
    java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> members) {
    }
    
    public final void onTitleChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onAmountChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onCategoryChange(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.model.ExpenseCategory value) {
    }
    
    public final void onPaidByChange(@org.jetbrains.annotations.NotNull()
    java.lang.String uid) {
    }
    
    public final void onSplitTypeChange(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.model.SplitType type) {
    }
    
    public final void onMemberToggle(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, boolean included) {
    }
    
    public final void onExactAmountChange(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onPercentageChange(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void saveExpense() {
    }
    
    private final void setError(java.lang.String message) {
    }
}