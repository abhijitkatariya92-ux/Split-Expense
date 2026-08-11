package com.example.splitshare.ui.screens.groups;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0012J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2 = {"Lcom/example/splitshare/ui/screens/groups/GroupFormViewModel;", "Landroidx/lifecycle/ViewModel;", "groupRepository", "Lcom/example/splitshare/data/repository/GroupRepository;", "authRepository", "Lcom/example/splitshare/data/repository/AuthRepository;", "<init>", "(Lcom/example/splitshare/data/repository/GroupRepository;Lcom/example/splitshare/data/repository/AuthRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/splitshare/ui/screens/groups/GroupFormUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onInputChange", "", "value", "", "createGroup", "ownerDisplayName", "joinGroup", "displayName", "setError", "message", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class GroupFormViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.GroupRepository groupRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.splitshare.ui.screens.groups.GroupFormUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.splitshare.ui.screens.groups.GroupFormUiState> uiState = null;
    
    @javax.inject.Inject()
    public GroupFormViewModel(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.GroupRepository groupRepository, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.AuthRepository authRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.splitshare.ui.screens.groups.GroupFormUiState> getUiState() {
        return null;
    }
    
    public final void onInputChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void createGroup(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerDisplayName) {
    }
    
    public final void joinGroup(@org.jetbrains.annotations.NotNull()
    java.lang.String displayName) {
    }
    
    private final void setError(java.lang.String message) {
    }
}