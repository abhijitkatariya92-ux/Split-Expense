package com.example.splitshare.ui.screens.groupsummary;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0018J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u000fJ\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u0018J\u0006\u0010!\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\""}, d2 = {"Lcom/example/splitshare/ui/screens/groupsummary/GroupSummaryViewModel;", "Landroidx/lifecycle/ViewModel;", "calculateGroupBalances", "Lcom/example/splitshare/domain/usecase/CalculateGroupBalancesUseCase;", "groupRepository", "Lcom/example/splitshare/data/repository/GroupRepository;", "expenseRepository", "Lcom/example/splitshare/data/repository/ExpenseRepository;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/example/splitshare/domain/usecase/CalculateGroupBalancesUseCase;Lcom/example/splitshare/data/repository/GroupRepository;Lcom/example/splitshare/data/repository/ExpenseRepository;Lcom/google/firebase/auth/FirebaseAuth;Landroidx/lifecycle/SavedStateHandle;)V", "groupId", "", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/splitshare/ui/screens/groupsummary/GroupSummaryUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "settleUp", "", "transaction", "Lcom/example/splitshare/domain/util/SimplifiedTransaction;", "deleteGroup", "removeMember", "uid", "addMember", "name", "refresh", "dismissError", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class GroupSummaryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.domain.usecase.CalculateGroupBalancesUseCase calculateGroupBalances = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.GroupRepository groupRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.ExpenseRepository expenseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String groupId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.splitshare.ui.screens.groupsummary.GroupSummaryUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.splitshare.ui.screens.groupsummary.GroupSummaryUiState> uiState = null;
    
    @javax.inject.Inject()
    public GroupSummaryViewModel(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.domain.usecase.CalculateGroupBalancesUseCase calculateGroupBalances, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.GroupRepository groupRepository, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.ExpenseRepository expenseRepository, @org.jetbrains.annotations.NotNull()
    com.google.firebase.auth.FirebaseAuth auth, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.splitshare.ui.screens.groupsummary.GroupSummaryUiState> getUiState() {
        return null;
    }
    
    public final void settleUp(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.domain.util.SimplifiedTransaction transaction) {
    }
    
    public final void deleteGroup() {
    }
    
    public final void removeMember(@org.jetbrains.annotations.NotNull()
    java.lang.String uid) {
    }
    
    public final void addMember(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void refresh() {
    }
    
    public final void dismissError() {
    }
}