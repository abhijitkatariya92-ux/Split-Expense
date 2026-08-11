package com.example.splitshare.ui.screens.groups;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u000fJ\u0006\u0010\u001d\u001a\u00020\u0018J\u0006\u0010\u001e\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000f8F\u00a2\u0006\u0006\u001a\u0004\b \u0010!\u00a8\u0006\""}, d2 = {"Lcom/example/splitshare/ui/screens/groups/GroupListViewModel;", "Landroidx/lifecycle/ViewModel;", "groupRepository", "Lcom/example/splitshare/data/repository/GroupRepository;", "authRepository", "Lcom/example/splitshare/data/repository/AuthRepository;", "expenseRepository", "Lcom/example/splitshare/data/repository/ExpenseRepository;", "<init>", "(Lcom/example/splitshare/data/repository/GroupRepository;Lcom/example/splitshare/data/repository/AuthRepository;Lcom/example/splitshare/data/repository/ExpenseRepository;)V", "_isSubmitting", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_isRefreshing", "_errorMessage", "", "_newlyCreatedGroup", "Lcom/example/splitshare/data/model/Group;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/example/splitshare/ui/screens/groups/GroupListUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "refresh", "", "createGroup", "name", "joinGroup", "code", "clearNewGroup", "clearError", "currentUserUid", "getCurrentUserUid", "()Ljava/lang/String;", "app_debug"})
@kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class GroupListViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.GroupRepository groupRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.ExpenseRepository expenseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isSubmitting = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isRefreshing = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _errorMessage = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.splitshare.data.model.Group> _newlyCreatedGroup = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.splitshare.ui.screens.groups.GroupListUiState> uiState = null;
    
    @javax.inject.Inject()
    public GroupListViewModel(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.GroupRepository groupRepository, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.ExpenseRepository expenseRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.splitshare.ui.screens.groups.GroupListUiState> getUiState() {
        return null;
    }
    
    public final void refresh() {
    }
    
    public final void createGroup(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void joinGroup(@org.jetbrains.annotations.NotNull()
    java.lang.String code) {
    }
    
    public final void clearNewGroup() {
    }
    
    public final void clearError() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCurrentUserUid() {
        return null;
    }
}