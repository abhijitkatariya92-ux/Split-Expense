package com.example.splitshare.data.repository

import com.example.splitshare.data.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    /** Emits the current signed-in uid, or null when signed out. Live for the app session. */
    fun observeAuthState(): Flow<String?>

    val currentUserUid: String?
    val currentUserDisplayName: String?

    val isMockMode: Boolean

    suspend fun signUp(email: String, password: String, displayName: String): Result<String>

    suspend fun signIn(email: String, password: String): Result<String>
    
    /** 
     * Start OTP verification. 
     * @return Result with UID if auto-verified immediately, or null if code was sent and needs manual entry.
     */
    suspend fun sendOtp(phoneNumber: String, activity: android.app.Activity): Result<String?>
    
    /** Verify the OTP code received via SMS */
    suspend fun verifyOtp(code: String): Result<String>

    suspend fun signInWithGoogle(idToken: String): Result<String>

    suspend fun signOut()

    suspend fun getUserProfile(uid: String): Result<User>

    suspend fun updateProfile(displayName: String, photoUrl: String?): Result<Unit>

    fun observeAllUsers(): Flow<List<User>>
}
