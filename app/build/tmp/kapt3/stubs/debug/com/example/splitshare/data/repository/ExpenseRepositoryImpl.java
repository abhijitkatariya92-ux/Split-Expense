package com.example.splitshare.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u001a2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u001a2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d2\u0006\u0010\u001e\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0004\b\u001f\u0010 J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001d2\u0006\u0010\u001e\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0004\b#\u0010 J&\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001d2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0004\b&\u0010\'J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d2\u0006\u0010)\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0004\b*\u0010+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\nR&\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u0013\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2 = {"Lcom/example/splitshare/data/repository/ExpenseRepositoryImpl;", "Lcom/example/splitshare/data/repository/ExpenseRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/google/firebase/auth/FirebaseAuth;)V", "isMockMode", "", "()Z", "isMockMode$delegate", "Lkotlin/Lazy;", "mockExpenses", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "", "Lcom/example/splitshare/data/model/Expense;", "mockSettlements", "Lcom/example/splitshare/data/model/Settlement;", "expensesCollection", "Lcom/google/firebase/firestore/CollectionReference;", "groupId", "settlementsCollection", "observeExpenses", "Lkotlinx/coroutines/flow/Flow;", "observeSettlements", "addExpense", "Lkotlin/Result;", "expense", "addExpense-gIAlu-s", "(Lcom/example/splitshare/data/model/Expense;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateExpense", "", "updateExpense-gIAlu-s", "deleteExpense", "expenseId", "deleteExpense-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordSettlement", "settlement", "recordSettlement-gIAlu-s", "(Lcom/example/splitshare/data/model/Settlement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ExpenseRepositoryImpl implements com.example.splitshare.data.repository.ExpenseRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy isMockMode$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, java.util.List<com.example.splitshare.data.model.Expense>>> mockExpenses = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, java.util.List<com.example.splitshare.data.model.Settlement>>> mockSettlements = null;
    
    @javax.inject.Inject()
    public ExpenseRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.google.firebase.firestore.FirebaseFirestore firestore, @org.jetbrains.annotations.NotNull()
    com.google.firebase.auth.FirebaseAuth auth) {
        super();
    }
    
    private final boolean isMockMode() {
        return false;
    }
    
    private final com.google.firebase.firestore.CollectionReference expensesCollection(java.lang.String groupId) {
        return null;
    }
    
    private final com.google.firebase.firestore.CollectionReference settlementsCollection(java.lang.String groupId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.Expense>> observeExpenses(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.Settlement>> observeSettlements(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId) {
        return null;
    }
}