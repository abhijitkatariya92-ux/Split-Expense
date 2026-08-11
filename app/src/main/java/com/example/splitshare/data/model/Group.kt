package com.example.splitshare.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class Group(
    @DocumentId
    val groupId: String = "",
    val name: String = "",
    val imageUrl: String? = null,
    val createdBy: String = "",
    @ServerTimestamp
    val createdAt: Date? = null,
    val inviteCode: String = "",
    val memberIds: List<String> = emptyList()
) {
    constructor() : this("", "", null, "", null, "", emptyList())
}

data class GroupMember(
    val uid: String = "",
    val displayName: String = "",
    val photoUrl: String? = null,
    @ServerTimestamp
    val joinedAt: Date? = null,
    val role: String = "MEMBER" // "OWNER" | "MEMBER"
) {
    constructor() : this("", "", null, null, "MEMBER")
}
