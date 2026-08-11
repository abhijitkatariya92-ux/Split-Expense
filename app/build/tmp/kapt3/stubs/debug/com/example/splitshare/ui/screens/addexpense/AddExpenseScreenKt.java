package com.example.splitshare.ui.screens.addexpense;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aH\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007\u001a\u0010\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0005H\u0003\u001a$\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u0011H\u0003\u001a2\u0010\u0012\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0011H\u0003\u001a$\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00172\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0011H\u0003\u001aT\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010\u00112\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00112\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0011H\u0003\u00a8\u0006\u001f"}, d2 = {"AddExpenseScreen", "", "groupMembers", "", "Lkotlin/Pair;", "", "onExpenseSaved", "Lkotlin/Function0;", "onBackClick", "viewModel", "Lcom/example/splitshare/ui/screens/addexpense/AddExpenseViewModel;", "SectionLabel", "text", "CategoryDropdown", "selected", "Lcom/example/splitshare/data/model/ExpenseCategory;", "onSelected", "Lkotlin/Function1;", "PaidByDropdown", "members", "Lcom/example/splitshare/ui/screens/addexpense/MemberSplitInput;", "selectedUid", "SplitTypeSelector", "Lcom/example/splitshare/data/model/SplitType;", "MemberSplitRow", "member", "splitType", "onToggle", "", "onExactAmountChange", "onPercentageChange", "app_debug"})
public final class AddExpenseScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void AddExpenseScreen(@org.jetbrains.annotations.NotNull()
    java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> groupMembers, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onExpenseSaved, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBackClick, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.ui.screens.addexpense.AddExpenseViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SectionLabel(java.lang.String text) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void CategoryDropdown(com.example.splitshare.data.model.ExpenseCategory selected, kotlin.jvm.functions.Function1<? super com.example.splitshare.data.model.ExpenseCategory, kotlin.Unit> onSelected) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void PaidByDropdown(java.util.List<com.example.splitshare.ui.screens.addexpense.MemberSplitInput> members, java.lang.String selectedUid, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSelected) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void SplitTypeSelector(com.example.splitshare.data.model.SplitType selected, kotlin.jvm.functions.Function1<? super com.example.splitshare.data.model.SplitType, kotlin.Unit> onSelected) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MemberSplitRow(com.example.splitshare.ui.screens.addexpense.MemberSplitInput member, com.example.splitshare.data.model.SplitType splitType, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onToggle, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onExactAmountChange, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onPercentageChange) {
    }
}