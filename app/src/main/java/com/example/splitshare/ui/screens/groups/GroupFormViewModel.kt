package com.example.splitshare.ui.screens.groups

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.splitshare.data.model.Group
import com.example.splitshare.data.repository.AuthRepository
import com.example.splitshare.data.repository.GroupRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GroupFormUiState(
    val nameOrCode: String = "",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
    val createdGroup: Group? = null
)

@HiltViewModel
class GroupFormViewModel @Inject constructor(
    private val groupRepository: GroupRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(GroupFormUiState())
    val uiState: StateFlow<GroupFormUiState> = _uiState

    fun onInputChange(value: String) {
        _uiState.value = _uiState.value.copy(nameOrCode = value)
    }

    fun createGroup(ownerDisplayName: String) {
        val name = _uiState.value.nameOrCode.trim()
        val uid = authRepository.currentUserUid
        if (name.isBlank()) return setError("Enter a group name")
        if (uid == null) return setError("Not signed in")

        _uiState.value = _uiState.value.copy(isSubmitting = true, errorMessage = null)
        viewModelScope.launch {
            groupRepository.createGroup(name, uid, ownerDisplayName)
                .onSuccess { group ->
                    _uiState.value = _uiState.value.copy(isSubmitting = false, createdGroup = group)
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(isSubmitting = false, errorMessage = e.message)
                }
        }
    }

    fun joinGroup(displayName: String) {
        val code = _uiState.value.nameOrCode.trim().uppercase()
        val uid = authRepository.currentUserUid
        if (code.isBlank()) return setError("Enter an invite code")
        if (uid == null) return setError("Not signed in")

        _uiState.value = _uiState.value.copy(isSubmitting = true, errorMessage = null)
        viewModelScope.launch {
            groupRepository.joinGroupByInviteCode(code, uid, displayName)
                .onSuccess { group ->
                    _uiState.value = _uiState.value.copy(isSubmitting = false, createdGroup = group)
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(isSubmitting = false, errorMessage = e.message)
                }
        }
    }

    private fun setError(message: String) {
        _uiState.value = _uiState.value.copy(errorMessage = message)
    }
}
