package com.example.splitshare.domain.usecase;

/**
 * Combines the live expenses + settlements streams for a group and derives
 * net balances and the simplified settle-up suggestions. Because this
 * subscribes to two Firestore listeners via [ExpenseRepository], every
 * remote change (from any group member, any device) re-emits automatically —
 * this is the "real-time balances" requirement.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/example/splitshare/domain/usecase/CalculateGroupBalancesUseCase;", "", "expenseRepository", "Lcom/example/splitshare/data/repository/ExpenseRepository;", "groupRepository", "Lcom/example/splitshare/data/repository/GroupRepository;", "<init>", "(Lcom/example/splitshare/data/repository/ExpenseRepository;Lcom/example/splitshare/data/repository/GroupRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/splitshare/domain/usecase/GroupBalanceResult;", "groupId", "", "app_debug"})
public final class CalculateGroupBalancesUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.ExpenseRepository expenseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.repository.GroupRepository groupRepository = null;
    
    @javax.inject.Inject()
    public CalculateGroupBalancesUseCase(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.ExpenseRepository expenseRepository, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.GroupRepository groupRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.splitshare.domain.usecase.GroupBalanceResult> invoke(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId) {
        return null;
    }
}