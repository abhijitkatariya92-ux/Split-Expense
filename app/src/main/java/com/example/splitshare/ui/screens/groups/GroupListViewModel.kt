package com.example.splitshare.ui.screens.groups

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.splitshare.data.model.Group
import com.example.splitshare.data.repository.AuthRepository
import com.example.splitshare.data.repository.ExpenseRepository
import com.example.splitshare.data.repository.GroupRepository
import com.example.splitshare.domain.util.DebtSimplifier
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GroupWithBalance(
    val group: Group,
    val userNetBalance: Double = 0.0,
    val userTotalPaid: Double = 0.0,
    val userTotalOwed: Double = 0.0
)

data class GroupListUiState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val groups: List<GroupWithBalance> = emptyList(),
    val errorMessage: String? = null,
    val isSubmitting: Boolean = false,
    val newlyCreatedGroup: Group? = null
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class GroupListViewModel @Inject constructor(
    private val groupRepository: GroupRepository,
    private val authRepository: AuthRepository,
    private val expenseRepository: ExpenseRepository
) : ViewModel() {

    private val _isSubmitting = MutableStateFlow(false)
    private val _isRefreshing = MutableStateFlow(false)
    private val _errorMessage = MutableStateFlow<String?>(null)
    private val _newlyCreatedGroup = MutableStateFlow<Group?>(null)

    val uiState: StateFlow<GroupListUiState> = combine(
        authRepository.observeAuthState(),
        _isSubmitting,
        _isRefreshing,
        _errorMessage,
        _newlyCreatedGroup
    ) { uid, submitting, refreshing, error, newGroup ->
        uid to (submitting to (refreshing to (error to newGroup)))
    }.flatMapLatest { (uid, data) ->
        val (submitting, data2) = data
        val (refreshing, data3) = data2
        val (error, newGroup) = data3
        
        if (uid == null) {
            flowOf(GroupListUiState(isLoading = false, isRefreshing = refreshing, groups = emptyList(), isSubmitting = submitting, errorMessage = error, newlyCreatedGroup = newGroup))
        } else {
            groupRepository.observeMyGroups(uid).flatMapLatest { groups ->
                if (groups.isEmpty()) {
                    flowOf(GroupListUiState(isLoading = false, isRefreshing = refreshing, groups = emptyList(), isSubmitting = submitting, errorMessage = error, newlyCreatedGroup = newGroup))
                } else {
                    val groupFlows = groups.map { group ->
                        combine(
                            expenseRepository.observeExpenses(group.groupId),
                            expenseRepository.observeSettlements(group.groupId)
                        ) { expenses, settlements ->
                            val balances = DebtSimplifier.computeMemberBalances(
                                expenses,
                                settlements,
                                group.memberIds
                            )
                            val userBalance = balances[uid]
                            GroupWithBalance(
                                group = group,
                                userNetBalance = userBalance?.netBalance ?: 0.0,
                                userTotalPaid = userBalance?.totalPaid ?: 0.0,
                                userTotalOwed = userBalance?.totalOwed ?: 0.0
                            )
                        }
                    }
                    combine(groupFlows) { groupWithBalances ->
                        GroupListUiState(
                            isLoading = false, 
                            isRefreshing = refreshing,
                            groups = groupWithBalances.toList(),
                            isSubmitting = submitting,
                            errorMessage = error,
                            newlyCreatedGroup = newGroup
                        )
                    }
                }
            }
        }
    }
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GroupListUiState())

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            // Firestore sync is real-time, but we can force a slight delay to show the refresh UI
            // and ensure the latest snapshots are being processed.
            kotlinx.coroutines.delay(800)
            _isRefreshing.value = false
        }
    }

    fun createGroup(name: String) {
        val uid = authRepository.currentUserUid
        val displayName = authRepository.currentUserDisplayName ?: "User"
        if (uid == null) {
            _errorMessage.value = "Not signed in"
            return
        }
        _isSubmitting.value = true
        _errorMessage.value = null
        viewModelScope.launch {
            groupRepository.createGroup(name, uid, displayName)
                .onSuccess { 
                    _isSubmitting.value = false
                    _newlyCreatedGroup.value = it
                }
                .onFailure { 
                    _isSubmitting.value = false
                    _errorMessage.value = it.message
                }
        }
    }

    fun joinGroup(code: String) {
        val uid = authRepository.currentUserUid
        val displayName = authRepository.currentUserDisplayName ?: "User"
        if (uid == null) {
            _errorMessage.value = "Not signed in"
            return
        }
        _isSubmitting.value = true
        _errorMessage.value = null
        viewModelScope.launch {
            groupRepository.joinGroupByInviteCode(code, uid, displayName)
                .onSuccess { 
                    _isSubmitting.value = false
                    _newlyCreatedGroup.value = it
                }
                .onFailure { 
                    _isSubmitting.value = false
                    _errorMessage.value = it.message
                }
        }
    }

    fun clearNewGroup() {
        _newlyCreatedGroup.value = null
    }

    fun clearError() {
        _errorMessage.value = null
    }

    val currentUserUid: String?
        get() = authRepository.currentUserUid
}
