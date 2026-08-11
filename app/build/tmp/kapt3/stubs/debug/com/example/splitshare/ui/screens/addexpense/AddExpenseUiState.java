package com.example.splitshare.ui.screens.addexpense;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0006H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\tH\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u00c6\u0003J\t\u0010&\u001a\u00020\u000eH\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u000eH\u00c6\u0003Jk\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001d\u00a8\u0006/"}, d2 = {"Lcom/example/splitshare/ui/screens/addexpense/AddExpenseUiState;", "", "title", "", "amountText", "category", "Lcom/example/splitshare/data/model/ExpenseCategory;", "paidByUid", "splitType", "Lcom/example/splitshare/data/model/SplitType;", "members", "", "Lcom/example/splitshare/ui/screens/addexpense/MemberSplitInput;", "isSaving", "", "validationError", "saveSuccess", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/splitshare/data/model/ExpenseCategory;Ljava/lang/String;Lcom/example/splitshare/data/model/SplitType;Ljava/util/List;ZLjava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getAmountText", "getCategory", "()Lcom/example/splitshare/data/model/ExpenseCategory;", "getPaidByUid", "getSplitType", "()Lcom/example/splitshare/data/model/SplitType;", "getMembers", "()Ljava/util/List;", "()Z", "getValidationError", "getSaveSuccess", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class AddExpenseUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String amountText = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.model.ExpenseCategory category = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String paidByUid = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.splitshare.data.model.SplitType splitType = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.splitshare.ui.screens.addexpense.MemberSplitInput> members = null;
    private final boolean isSaving = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String validationError = null;
    private final boolean saveSuccess = false;
    
    public AddExpenseUiState(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String amountText, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.model.ExpenseCategory category, @org.jetbrains.annotations.NotNull()
    java.lang.String paidByUid, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.model.SplitType splitType, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.splitshare.ui.screens.addexpense.MemberSplitInput> members, boolean isSaving, @org.jetbrains.annotations.Nullable()
    java.lang.String validationError, boolean saveSuccess) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getAmountText() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.splitshare.data.model.ExpenseCategory getCategory() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPaidByUid() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.splitshare.data.model.SplitType getSplitType() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.splitshare.ui.screens.addexpense.MemberSplitInput> getMembers() {
        return null;
    }
    
    public final boolean isSaving() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getValidationError() {
        return null;
    }
    
    public final boolean getSaveSuccess() {
        return false;
    }
    
    public AddExpenseUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.splitshare.data.model.ExpenseCategory component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.splitshare.data.model.SplitType component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.splitshare.ui.screens.addexpense.MemberSplitInput> component6() {
        return null;
    }
    
    public final boolean component7() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    public final boolean component9() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.splitshare.ui.screens.addexpense.AddExpenseUiState copy(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String amountText, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.model.ExpenseCategory category, @org.jetbrains.annotations.NotNull()
    java.lang.String paidByUid, @org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.model.SplitType splitType, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.splitshare.ui.screens.addexpense.MemberSplitInput> members, boolean isSaving, @org.jetbrains.annotations.Nullable()
    java.lang.String validationError, boolean saveSuccess) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}