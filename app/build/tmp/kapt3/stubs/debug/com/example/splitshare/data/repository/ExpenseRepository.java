package com.example.splitshare.data.repository;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0004\b\u0011\u0010\u000eJ&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\u0017\u001a\u00020\tH\u00a6@\u00a2\u0006\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001a\u00c0\u0006\u0003"}, d2 = {"Lcom/example/splitshare/data/repository/ExpenseRepository;", "", "observeExpenses", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/splitshare/data/model/Expense;", "groupId", "", "observeSettlements", "Lcom/example/splitshare/data/model/Settlement;", "addExpense", "Lkotlin/Result;", "expense", "addExpense-gIAlu-s", "(Lcom/example/splitshare/data/model/Expense;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateExpense", "", "updateExpense-gIAlu-s", "deleteExpense", "expenseId", "deleteExpense-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordSettlement", "settlement", "recordSettlement-gIAlu-s", "(Lcom/example/splitshare/data/model/Settlement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ExpenseRepository {
    
    /**
     * Live stream of all expenses in a group, ordered by date desc.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.Expense>> observeExpenses(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId);
    
    /**
     * Live stream of all settlements in a group.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.Settlement>> observeSettlements(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId);
}