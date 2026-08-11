package com.example.splitshare.data.repository

import com.example.splitshare.data.model.Group
import com.example.splitshare.data.model.GroupMember
import kotlinx.coroutines.flow.Flow

interface GroupRepository {

    /** Live list of groups the given user belongs to. */
    fun observeMyGroups(uid: String): Flow<List<Group>>

    /** Live list of members for a single group (name/photo for balance rows etc). */
    fun observeMembers(groupId: String): Flow<List<GroupMember>>

    suspend fun createGroup(name: String, ownerUid: String, ownerName: String): Result<Group>

    suspend fun joinGroupByInviteCode(inviteCode: String, uid: String, displayName: String): Result<Group>

    suspend fun getGroup(groupId: String): Result<Group>

    suspend fun deleteGroup(groupId: String): Result<Unit>

    suspend fun removeMemberFromGroup(groupId: String, uid: String): Result<Unit>

    /** Manually add a member by name (e.g. for users not on the app yet) */
    suspend fun addMemberManually(groupId: String, displayName: String): Result<GroupMember>
}
