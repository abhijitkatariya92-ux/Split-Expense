package com.example.splitshare.ui.screens.groupsummary

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.splitshare.data.model.Settlement
import com.example.splitshare.data.repository.ExpenseRepository
import com.example.splitshare.data.repository.GroupRepository
import com.example.splitshare.domain.usecase.CalculateGroupBalancesUseCase
import com.example.splitshare.domain.util.MemberBalance
import com.example.splitshare.domain.util.SimplifiedTransaction
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GroupSummaryUiState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val currentUserUid: String = "",
    val inviteCode: String = "",
    val memberBalances: Map<String, MemberBalance> = emptyMap(),
    val suggestedSettlements: List<SimplifiedTransaction> = emptyList(),
    val errorMessage: String? = null,
    val isDeleted: Boolean = false
)

@HiltViewModel
class GroupSummaryViewModel @Inject constructor(
    private val calculateGroupBalances: CalculateGroupBalancesUseCase,
    private val groupRepository: GroupRepository,
    private val expenseRepository: ExpenseRepository,
    private val auth: FirebaseAuth,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val groupId: String = checkNotNull(savedStateHandle["groupId"])

    private val _uiState = MutableStateFlow(
        GroupSummaryUiState(currentUserUid = auth.currentUser?.uid.orEmpty())
    )

    val uiState: StateFlow<GroupSummaryUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            groupRepository.getGroup(groupId).onSuccess { group ->
                _uiState.value = _uiState.value.copy(inviteCode = group.inviteCode)
            }

            calculateGroupBalances(groupId)
                .collect { result ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        memberBalances = result.memberBalances,
                        suggestedSettlements = result.suggestedSettlements
                    )
                }
        }
    }

    fun settleUp(transaction: SimplifiedTransaction) {
        viewModelScope.launch {
            val settlement = Settlement(
                groupId = groupId,
                fromUid = transaction.from,
                toUid = transaction.to,
                amount = transaction.amount,
                createdBy = auth.currentUser?.uid.orEmpty()
            )
            expenseRepository.recordSettlement(settlement)
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(errorMessage = e.message)
                }
        }
    }

    fun deleteGroup() {
        viewModelScope.launch {
            groupRepository.deleteGroup(groupId)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(isDeleted = true)
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(errorMessage = e.message)
                }
        }
    }

    fun removeMember(uid: String) {
        viewModelScope.launch {
            groupRepository.removeMemberFromGroup(groupId, uid)
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(errorMessage = e.message)
                }
        }
    }

    fun addMember(name: String) {
        if (name.isBlank()) return
        viewModelScope.launch {
            groupRepository.addMemberManually(groupId, name)
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(errorMessage = e.message)
                }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isRefreshing = true)
            kotlinx.coroutines.delay(800)
            _uiState.value = _uiState.value.copy(isRefreshing = false)
        }
    }

    fun dismissError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}
