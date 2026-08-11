package com.example.splitshare.domain.util;

/**
 * Pure, side-effect-free domain logic — no Firestore/Android dependencies,
 * fully unit-testable.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\tJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0005J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011J(\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00052\u0006\u0010\u0015\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\t\u00a8\u0006\u0017"}, d2 = {"Lcom/example/splitshare/domain/util/DebtSimplifier;", "", "<init>", "()V", "computeMemberBalances", "", "", "Lcom/example/splitshare/domain/util/MemberBalance;", "expenses", "", "Lcom/example/splitshare/data/model/Expense;", "settlements", "Lcom/example/splitshare/data/model/Settlement;", "memberIds", "simplifyDebts", "Lcom/example/splitshare/domain/util/SimplifiedTransaction;", "netBalances", "", "roundToCents", "value", "splitEqually", "totalAmount", "participantUids", "app_debug"})
public final class DebtSimplifier {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.splitshare.domain.util.DebtSimplifier INSTANCE = null;
    
    private DebtSimplifier() {
        super();
    }
    
    /**
     * @param expenses all expenses in the group
     * @param settlements all recorded "settle up" payments in the group
     * @return map of uid -> MemberBalance
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, com.example.splitshare.domain.util.MemberBalance> computeMemberBalances(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.splitshare.data.model.Expense> expenses, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.splitshare.data.model.Settlement> settlements, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> memberIds) {
        return null;
    }
    
    /**
     * Greedy min-cash-flow simplification.
     * Time complexity: O(n^2) where n = number of members with non-zero balance —
     * trivial for typical group sizes (<100 members).
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.splitshare.domain.util.SimplifiedTransaction> simplifyDebts(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Double> netBalances) {
        return null;
    }
    
    public final double roundToCents(double value) {
        return 0.0;
    }
    
    /**
     * Convenience: split [totalAmount] equally among [participantUids], cents-safe.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, java.lang.Double> splitEqually(double totalAmount, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> participantUids) {
        return null;
    }
}