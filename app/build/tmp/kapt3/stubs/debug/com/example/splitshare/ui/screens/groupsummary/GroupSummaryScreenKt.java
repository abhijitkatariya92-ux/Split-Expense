package com.example.splitshare.ui.screens.groupsummary;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a6\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a\u0010\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0003H\u0003\u001a$\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003\u001a.\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a\u001e\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0002\u001a\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0002\u00a8\u0006\u001e"}, d2 = {"GroupSummaryScreen", "", "groupName", "", "onAddExpenseClick", "Lkotlin/Function0;", "onBackClick", "viewModel", "Lcom/example/splitshare/ui/screens/groupsummary/GroupSummaryViewModel;", "SectionHeader", "title", "YourBalanceCard", "currentUserUid", "memberBalances", "", "Lcom/example/splitshare/domain/util/MemberBalance;", "BalanceRow", "uid", "balance", "isCurrentUser", "", "onRemoveClick", "SettlementSuggestionRow", "transaction", "Lcom/example/splitshare/domain/util/SimplifiedTransaction;", "onSettleClick", "formatAmount", "amount", "", "formatSignedAmount", "app_debug"})
public final class GroupSummaryScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void GroupSummaryScreen(@org.jetbrains.annotations.NotNull()
    java.lang.String groupName, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onAddExpenseClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBackClick, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.ui.screens.groupsummary.GroupSummaryViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SectionHeader(java.lang.String title) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void YourBalanceCard(java.lang.String currentUserUid, java.util.Map<java.lang.String, com.example.splitshare.domain.util.MemberBalance> memberBalances) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void BalanceRow(java.lang.String uid, com.example.splitshare.domain.util.MemberBalance balance, boolean isCurrentUser, kotlin.jvm.functions.Function0<kotlin.Unit> onRemoveClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SettlementSuggestionRow(com.example.splitshare.domain.util.SimplifiedTransaction transaction, kotlin.jvm.functions.Function0<kotlin.Unit> onSettleClick) {
    }
    
    private static final java.lang.String formatAmount(double amount) {
        return null;
    }
    
    private static final java.lang.String formatSignedAmount(double amount) {
        return null;
    }
}