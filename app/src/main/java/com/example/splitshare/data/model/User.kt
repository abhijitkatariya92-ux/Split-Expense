package com.example.splitshare.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

/**
 * Firestore document shape for /users/{uid}
 * No-arg constructor + var properties are required for Firestore's
 * automatic POJO (de)serialization.
 */
data class User(
    @DocumentId
    val uid: String = "",
    val displayName: String = "",
    val email: String = "",
    val photoUrl: String? = null,
    @ServerTimestamp
    val createdAt: Date? = null,
    val groupIds: List<String> = emptyList()
) {
    // Firestore requires a no-arg constructor for reflection-based mapping
    constructor() : this("", "", "", null, null, emptyList())
}
