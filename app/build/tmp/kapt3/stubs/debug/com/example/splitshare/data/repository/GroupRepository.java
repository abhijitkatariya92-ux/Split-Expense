package com.example.splitshare.data.repository;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00032\u0006\u0010\n\u001a\u00020\u0007H&J.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0004\b\u0015\u0010\u0011J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\n\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\u0006\u0010\n\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0004\b\u001b\u0010\u0018J&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0004\b\u001d\u0010\u001eJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0004\b \u0010\u001e\u00a8\u0006!\u00c0\u0006\u0003"}, d2 = {"Lcom/example/splitshare/data/repository/GroupRepository;", "", "observeMyGroups", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/splitshare/data/model/Group;", "uid", "", "observeMembers", "Lcom/example/splitshare/data/model/GroupMember;", "groupId", "createGroup", "Lkotlin/Result;", "name", "ownerUid", "ownerName", "createGroup-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinGroupByInviteCode", "inviteCode", "displayName", "joinGroupByInviteCode-BWLJW6A", "getGroup", "getGroup-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGroup", "", "deleteGroup-gIAlu-s", "removeMemberFromGroup", "removeMemberFromGroup-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addMemberManually", "addMemberManually-0E7RQCE", "app_debug"})
public abstract interface GroupRepository {
    
    /**
     * Live list of groups the given user belongs to.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.Group>> observeMyGroups(@org.jetbrains.annotations.NotNull()
    java.lang.String uid);
    
    /**
     * Live list of members for a single group (name/photo for balance rows etc).
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.splitshare.data.model.GroupMember>> observeMembers(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId);
}