package com.example.splitshare.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0013H\u0002J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u001c\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000f0\u001a2\u0006\u0010\u0018\u001a\u00020\u0013H\u0016J.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0004\b\"\u0010#J.\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0004\b\'\u0010#J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u0010\u0018\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u001e2\u0006\u0010\u0018\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0004\b-\u0010*J&\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u001e2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0004\b/\u00100J&\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0004\b2\u00100J\u0012\u00103\u001a\u00020\u00132\b\b\u0002\u00104\u001a\u000205H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\nR\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000f0\u00120\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00066"}, d2 = {"Lcom/example/splitshare/data/repository/GroupRepositoryImpl;", "Lcom/example/splitshare/data/repository/GroupRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/google/firebase/auth/FirebaseAuth;)V", "isMockMode", "", "()Z", "isMockMode$delegate", "Lkotlin/Lazy;", "mockGroups", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/example/splitshare/data/model/Group;", "mockMembersMap", "", "", "Lcom/example/splitshare/data/model/GroupMember;", "groupsCollection", "Lcom/google/firebase/firestore/CollectionReference;", "membersCollection", "groupId", "observeMyGroups", "Lkotlinx/coroutines/flow/Flow;", "uid", "observeMembers", "createGroup", "Lkotlin/Result;", "name", "ownerUid", "ownerName", "createGroup-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinGroupByInviteCode", "inviteCode", "displayName", "joinGroupByInviteCode-BWLJW6A", "getGroup", "getGroup-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGroup", "", "deleteGroup-gIAlu-s", "removeMemberFromGroup", "removeMemberFromGroup-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addMemberManually", "addMemberManually-0E7RQCE", "generateInviteCode", "length", "", "app_debug"})
public final class GroupRepositoryImpl implements com.example.splitshare.data.repository.GroupRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy isMockMode$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.splitshare.data.model.Group>> mockGroups = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, java.util.List<com.example.splitshare.data.model.GroupMember>>> mockMembersMap = null;
    
    @javax.inject.Inject()
    public GroupRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.google.firebase.firestore.FirebaseFirestore firestore, @org.jetbrains.annotations.NotNull()
    com.google.firebase.auth.FirebaseAuth auth) {
        super();
    }
    
    private final boolean isMockMode() {
        return false;
    }
    
    private final com.google.firebase.firestore.CollectionReference groupsCollection() {
        return null;
    }
    
    private final com.google.firebase.firestore.CollectionReference membersCollection(java.lang.String groupId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.Group>> observeMyGroups(@org.jetbrains.annotations.NotNull()
    java.lang.String uid) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.GroupMember>> observeMembers(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId) {
        return null;
    }
    
    private final java.lang.String generateInviteCode(int length) {
        return null;
    }
}