package com.example.splitshare.data.repository

import com.example.splitshare.data.model.Group
import com.example.splitshare.data.model.GroupMember
import com.example.splitshare.data.remote.FirestoreCollections.GROUPS
import com.example.splitshare.data.remote.FirestoreCollections.MEMBERS
import com.example.splitshare.data.remote.FirestoreCollections.USERS
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import kotlin.random.Random
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GroupRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth
) : GroupRepository {

    private val isMockMode by lazy {
        try {
            auth.app.options.apiKey == "REPLACE_ME" || auth.app.options.apiKey.isBlank()
        } catch (e: Exception) {
            true
        }
    }

    // Mock data storage to simulate persistence in mock mode
    private val mockGroups = kotlinx.coroutines.flow.MutableStateFlow(
        listOf(
            Group(
                groupId = "mock-group-1",
                name = "Trip to Europe",
                createdBy = "mock-user-123",
                inviteCode = "EUR123",
                memberIds = listOf("mock-user-123")
            ),
            Group(
                groupId = "mock-group-2",
                name = "Roommates",
                createdBy = "other-uid",
                inviteCode = "ROOM456",
                memberIds = listOf("mock-user-123", "other-uid")
            )
        )
    )

    private val mockMembersMap = kotlinx.coroutines.flow.MutableStateFlow(
        mapOf(
            "mock-group-1" to listOf(
                GroupMember(uid = "mock-user-123", displayName = "Demo User", role = "OWNER")
            ),
            "mock-group-2" to listOf(
                GroupMember(uid = "mock-user-123", displayName = "Demo User", role = "MEMBER"),
                GroupMember(uid = "other-uid", displayName = "John Doe", role = "OWNER")
            )
        )
    )

    private fun groupsCollection() = firestore.collection(GROUPS)
    private fun membersCollection(groupId: String) =
        groupsCollection().document(groupId).collection(MEMBERS)

    override fun observeMyGroups(uid: String): Flow<List<Group>> = if (isMockMode) {
        mockGroups.map { list -> list.filter { uid in it.memberIds } }
    } else callbackFlow {
        val registration = groupsCollection()
            .whereArrayContains("memberIds", uid)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snapshot?.toObjects(Group::class.java) ?: emptyList())
            }
        awaitClose { registration.remove() }
    }

    override fun observeMembers(groupId: String): Flow<List<GroupMember>> = if (isMockMode) {
        mockMembersMap.map { it[groupId] ?: emptyList<GroupMember>() }
    } else callbackFlow {
        val registration = membersCollection(groupId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snapshot?.toObjects(GroupMember::class.java) ?: emptyList())
            }
        awaitClose { registration.remove() }
    }

    override suspend fun createGroup(
        name: String,
        ownerUid: String,
        ownerName: String
    ): Result<Group> = runCatching {
        if (isMockMode) {
            val group = Group(
                groupId = "mock-group-${Random.nextInt(10000)}",
                name = name,
                createdBy = ownerUid,
                inviteCode = generateInviteCode(),
                memberIds = listOf(ownerUid)
            )
            val ownerMember = GroupMember(uid = ownerUid, displayName = ownerName, role = "OWNER")
            
            mockGroups.value = mockGroups.value + group
            mockMembersMap.value = mockMembersMap.value + (group.groupId to listOf(ownerMember))
            group
        } else {
            val groupRef = groupsCollection().document()
            val inviteCode = generateInviteCode()

            val group = Group(
                groupId = groupRef.id,
                name = name,
                createdBy = ownerUid,
                inviteCode = inviteCode,
                memberIds = listOf(ownerUid)
            )

            val ownerMember = GroupMember(
                uid = ownerUid,
                displayName = ownerName,
                role = "OWNER"
            )

            // Batch write keeps the group doc + first member doc + the user's
            // denormalized groupIds list consistent.
            firestore.runBatch { batch ->
                batch.set(groupRef, group)
                batch.set(groupRef.collection(MEMBERS).document(ownerUid), ownerMember)
                batch.update(
                    firestore.collection(USERS).document(ownerUid),
                    "groupIds", FieldValue.arrayUnion(groupRef.id)
                )
            }.await()

            group
        }
    }

    override suspend fun joinGroupByInviteCode(
        inviteCode: String,
        uid: String,
        displayName: String
    ): Result<Group> = runCatching {
        if (isMockMode) {
            val group = mockGroups.value.find { it.inviteCode == inviteCode }
                ?: error("Invalid invite code")
            
            if (uid in group.memberIds) return@runCatching group
            
            val updatedGroup = group.copy(memberIds = group.memberIds + uid)
            val newMember = GroupMember(uid = uid, displayName = displayName, role = "MEMBER")
            
            mockGroups.value = mockGroups.value.map { if (it.groupId == group.groupId) updatedGroup else it }
            mockMembersMap.value = mockMembersMap.value + (group.groupId to (mockMembersMap.value[group.groupId].orEmpty() + newMember))
            updatedGroup
        } else {
            val querySnapshot = groupsCollection()
                .whereEqualTo("inviteCode", inviteCode)
                .limit(1)
                .get()
                .await()

            val groupDoc = querySnapshot.documents.firstOrNull()
                ?: error("Invalid invite code")
            val group = groupDoc.toObject(Group::class.java) ?: error("Malformed group data")

            if (uid in group.memberIds) return@runCatching group // already a member, idempotent

            val groupRef = groupsCollection().document(group.groupId)
            val newMember = GroupMember(uid = uid, displayName = displayName, role = "MEMBER")

            firestore.runBatch { batch ->
                batch.update(groupRef, "memberIds", FieldValue.arrayUnion(uid))
                batch.set(groupRef.collection(MEMBERS).document(uid), newMember)
                batch.update(
                    firestore.collection(USERS).document(uid),
                    "groupIds", FieldValue.arrayUnion(group.groupId)
                )
            }.await()

            group.copy(memberIds = group.memberIds + uid)
        }
    }

    override suspend fun getGroup(groupId: String): Result<Group> = runCatching {
        if (isMockMode) {
            Group(
                groupId = groupId,
                name = "Mock Group",
                createdBy = "mock-user-123",
                inviteCode = "MOCK12",
                memberIds = listOf("mock-user-123")
            )
        } else {
            val snapshot = groupsCollection().document(groupId).get().await()
            snapshot.toObject(Group::class.java) ?: error("Group not found")
        }
    }

    override suspend fun deleteGroup(groupId: String): Result<Unit> = runCatching {
        if (isMockMode) {
            mockGroups.value = mockGroups.value.filter { it.groupId != groupId }
            mockMembersMap.value = mockMembersMap.value.filterKeys { it != groupId }
            Unit
        } else {
            // In a production app, you'd also delete subcollections (expenses, settlements, etc.)
            // using a Cloud Function or recursive delete. Here we do a basic doc delete.
            val group = getGroup(groupId).getOrThrow()
            firestore.runBatch { batch ->
                batch.delete(groupsCollection().document(groupId))
                // Remove group from all members' denormalized lists
                group.memberIds.forEach { uid ->
                    batch.update(
                        firestore.collection(USERS).document(uid),
                        "groupIds", FieldValue.arrayRemove(groupId)
                    )
                }
            }.await()
        }
    }

    override suspend fun removeMemberFromGroup(groupId: String, uid: String): Result<Unit> = runCatching {
        if (isMockMode) {
            val group = mockGroups.value.find { it.groupId == groupId }
            if (group != null) {
                val updatedGroup = group.copy(memberIds = group.memberIds - uid)
                mockGroups.value = mockGroups.value.map { if (it.groupId == groupId) updatedGroup else it }
            }
            mockMembersMap.value = mockMembersMap.value + (groupId to (mockMembersMap.value[groupId].orEmpty().filter { it.uid != uid }))
            Unit
        } else {
            firestore.runBatch { batch ->
                batch.update(groupsCollection().document(groupId), "memberIds", FieldValue.arrayRemove(uid))
                batch.delete(membersCollection(groupId).document(uid))
                batch.update(
                    firestore.collection(USERS).document(uid),
                    "groupIds", FieldValue.arrayRemove(groupId)
                )
            }.await()
        }
    }

    override suspend fun addMemberManually(groupId: String, displayName: String): Result<GroupMember> = runCatching {
        if (isMockMode) {
            val newMember = GroupMember(uid = "manual-${Random.nextInt(10000)}", displayName = displayName, role = "MEMBER")
            val group = mockGroups.value.find { it.groupId == groupId } ?: error("Group not found")
            
            val updatedGroup = group.copy(memberIds = group.memberIds + newMember.uid)
            mockGroups.value = mockGroups.value.map { if (it.groupId == groupId) updatedGroup else it }
            mockMembersMap.value = mockMembersMap.value + (groupId to (mockMembersMap.value[groupId].orEmpty() + newMember))
            newMember
        } else {
            val groupRef = groupsCollection().document(groupId)
            val memberUid = "guest_${System.currentTimeMillis()}"
            val newMember = GroupMember(uid = memberUid, displayName = displayName, role = "MEMBER")
            
            firestore.runBatch { batch ->
                batch.update(groupRef, "memberIds", FieldValue.arrayUnion(memberUid))
                batch.set(groupRef.collection(MEMBERS).document(memberUid), newMember)
            }.await()
            newMember
        }
    }

    private fun generateInviteCode(length: Int = 6): String {
        val chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789" // no ambiguous 0/O/1/I
        return (1..length).map { chars[Random.nextInt(chars.length)] }.joinToString("")
    }
}
