package com.example.splitshare.data.repository;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&J.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000e2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH\u00a6@\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u001e\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0004\b\u001f\u0010 J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\"\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0004\b#\u0010 J\u000e\u0010$\u001a\u00020%H\u00a6@\u00a2\u0006\u0002\u0010&J\u001e\u0010\'\u001a\b\u0012\u0004\u0012\u00020(0\u000e2\u0006\u0010)\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0004\b*\u0010 J(\u0010+\u001a\b\u0012\u0004\u0012\u00020%0\u000e2\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\u0004H\u00a6@\u00a2\u0006\u0004\b-\u0010\u0016J\u0014\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0/0\u0003H&R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\f\u00a8\u00060\u00c0\u0006\u0003"}, d2 = {"Lcom/example/splitshare/data/repository/AuthRepository;", "", "observeAuthState", "Lkotlinx/coroutines/flow/Flow;", "", "currentUserUid", "getCurrentUserUid", "()Ljava/lang/String;", "currentUserDisplayName", "getCurrentUserDisplayName", "isMockMode", "", "()Z", "signUp", "Lkotlin/Result;", "email", "password", "displayName", "signUp-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signIn", "signIn-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendOtp", "phoneNumber", "activity", "Landroid/app/Activity;", "sendOtp-0E7RQCE", "(Ljava/lang/String;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyOtp", "code", "verifyOtp-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signInWithGoogle", "idToken", "signInWithGoogle-gIAlu-s", "signOut", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserProfile", "Lcom/example/splitshare/data/model/User;", "uid", "getUserProfile-gIAlu-s", "updateProfile", "photoUrl", "updateProfile-0E7RQCE", "observeAllUsers", "", "app_debug"})
public abstract interface AuthRepository {
    
    /**
     * Emits the current signed-in uid, or null when signed out. Live for the app session.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.String> observeAuthState();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.String getCurrentUserUid();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.String getCurrentUserDisplayName();
    
    public abstract boolean isMockMode();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object signOut(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.User>> observeAllUsers();
}