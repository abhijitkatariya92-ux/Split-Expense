package com.example.splitshare.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.splitshare.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthFormState(
    val email: String = "",
    val password: String = "",
    val displayName: String = "",
    val phoneNumber: String = "",
    val otpCode: String = "",
    val isOtpSent: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    /** null while unknown/signed-out, non-null uid once signed in. Drives the start destination. */
    val authState: StateFlow<String?> = authRepository.observeAuthState()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), authRepository.currentUserUid)

    private val _formState = MutableStateFlow(AuthFormState())
    val formState: StateFlow<AuthFormState> = _formState

    val isMockMode: Boolean = authRepository.isMockMode

    fun onEmailChange(value: String) { _formState.value = _formState.value.copy(email = value) }
    fun onPasswordChange(value: String) { _formState.value = _formState.value.copy(password = value) }
    fun onDisplayNameChange(value: String) { _formState.value = _formState.value.copy(displayName = value) }
    fun onPhoneNumberChange(value: String) { _formState.value = _formState.value.copy(phoneNumber = value) }
    fun onOtpCodeChange(value: String) { _formState.value = _formState.value.copy(otpCode = value) }

    fun sendOtp(activity: android.app.Activity, onAutoLogin: () -> Unit) {
        var phone = _formState.value.phoneNumber.trim()
        if (phone.isEmpty()) {
            _formState.value = _formState.value.copy(errorMessage = "Enter phone number")
            return
        }
        
        // Firebase requires E.164 format (e.g., +11234567890)
        if (!phone.startsWith("+")) {
            _formState.value = _formState.value.copy(
                errorMessage = "Include country code starting with + (e.g. +91...)"
            )
            return
        }

        _formState.value = _formState.value.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            authRepository.sendOtp(phone, activity)
                .onSuccess { uid ->
                    if (uid != null) {
                        // Auto-verified (e.g., SIM already on device)
                        _formState.value = _formState.value.copy(isLoading = false)
                        onAutoLogin()
                    } else {
                        // Code sent, show manual entry
                        _formState.value = _formState.value.copy(isLoading = false, isOtpSent = true)
                    }
                }
                .onFailure { e ->
                    _formState.value = _formState.value.copy(isLoading = false, errorMessage = e.message)
                }
        }
    }

    fun verifyOtp(onSuccess: () -> Unit) {
        val code = _formState.value.otpCode.trim()
        if (code.isEmpty()) {
            _formState.value = _formState.value.copy(errorMessage = "Enter OTP code")
            return
        }
        _formState.value = _formState.value.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            authRepository.verifyOtp(code)
                .onSuccess {
                    _formState.value = _formState.value.copy(isLoading = false)
                    onSuccess()
                }
                .onFailure { e ->
                    _formState.value = _formState.value.copy(isLoading = false, errorMessage = e.message)
                }
        }
    }

    fun signIn(onSuccess: () -> Unit) {
        val state = _formState.value
        if (state.email.isBlank() || state.password.isBlank()) {
            _formState.value = state.copy(errorMessage = "Enter email and password")
            return
        }
        _formState.value = state.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            authRepository.signIn(state.email.trim(), state.password)
                .onSuccess {
                    _formState.value = _formState.value.copy(isLoading = false)
                    onSuccess()
                }
                .onFailure { e ->
                    _formState.value = _formState.value.copy(isLoading = false, errorMessage = e.message)
                }
        }
    }

    fun signUp(onSuccess: () -> Unit) {
        val state = _formState.value
        if (state.displayName.isBlank() || state.email.isBlank() || state.password.length < 6) {
            _formState.value = state.copy(errorMessage = "Fill all fields (password ≥ 6 chars)")
            return
        }
        _formState.value = state.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            authRepository.signUp(state.email.trim(), state.password, state.displayName.trim())
                .onSuccess {
                    _formState.value = _formState.value.copy(isLoading = false)
                    onSuccess()
                }
                .onFailure { e ->
                    _formState.value = _formState.value.copy(isLoading = false, errorMessage = e.message)
                }
        }
    }

    fun signInWithGoogleIdToken(idToken: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _formState.value = _formState.value.copy(isLoading = true, errorMessage = null)
            authRepository.signInWithGoogle(idToken)
                .onSuccess {
                    _formState.value = _formState.value.copy(isLoading = false)
                    onSuccess()
                }
                .onFailure { e ->
                    _formState.value = _formState.value.copy(isLoading = false, errorMessage = e.message)
                }
        }
    }

    fun signOut() {
        viewModelScope.launch { authRepository.signOut() }
    }

    fun dismissError() {
        _formState.value = _formState.value.copy(errorMessage = null)
    }

    fun onGoogleSignInError(error: String) {
        _formState.value = _formState.value.copy(isLoading = false, errorMessage = error)
    }
}
