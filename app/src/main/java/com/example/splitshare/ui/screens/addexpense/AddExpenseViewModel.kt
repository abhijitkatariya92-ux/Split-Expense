package com.example.splitshare.ui.screens.addexpense

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.splitshare.data.model.Expense
import com.example.splitshare.data.model.ExpenseCategory
import com.example.splitshare.data.model.ExpenseSplit
import com.example.splitshare.data.model.SplitType
import com.example.splitshare.data.repository.ExpenseRepository
import com.example.splitshare.domain.util.DebtSimplifier
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MemberSplitInput(
    val uid: String,
    val displayName: String,
    val isIncluded: Boolean = true,
    val exactAmountText: String = "",     // used when splitType == EXACT
    val percentageText: String = ""       // used when splitType == PERCENTAGE
)

data class AddExpenseUiState(
    val title: String = "",
    val amountText: String = "",
    val category: ExpenseCategory = ExpenseCategory.OTHER,
    val paidByUid: String = "",
    val splitType: SplitType = SplitType.EQUAL,
    val members: List<MemberSplitInput> = emptyList(),
    val isSaving: Boolean = false,
    val validationError: String? = null,
    val saveSuccess: Boolean = false
)

@HiltViewModel
class AddExpenseViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository,
    private val auth: FirebaseAuth,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val groupId: String = checkNotNull(savedStateHandle["groupId"])

    private val _uiState = MutableStateFlow(AddExpenseUiState())
    val uiState: StateFlow<AddExpenseUiState> = _uiState.asStateFlow()

    /** Called once the host screen resolves group members (name/uid list). */
    fun initMembers(members: List<Pair<String, String>>) {
        val currentUid = auth.currentUser?.uid.orEmpty()
        _uiState.update {
            it.copy(
                members = members.map { (uid, name) -> MemberSplitInput(uid, name) },
                paidByUid = currentUid.ifEmpty { members.firstOrNull()?.first.orEmpty() }
            )
        }
    }

    fun onTitleChange(value: String) = _uiState.update { it.copy(title = value) }
    fun onAmountChange(value: String) = _uiState.update { it.copy(amountText = value) }
    fun onCategoryChange(value: ExpenseCategory) = _uiState.update { it.copy(category = value) }
    fun onPaidByChange(uid: String) = _uiState.update { it.copy(paidByUid = uid) }
    fun onSplitTypeChange(type: SplitType) = _uiState.update { it.copy(splitType = type) }

    fun onMemberToggle(uid: String, included: Boolean) = _uiState.update { state ->
        state.copy(members = state.members.map {
            if (it.uid == uid) it.copy(isIncluded = included) else it
        })
    }

    fun onExactAmountChange(uid: String, value: String) = _uiState.update { state ->
        state.copy(members = state.members.map {
            if (it.uid == uid) it.copy(exactAmountText = value) else it
        })
    }

    fun onPercentageChange(uid: String, value: String) = _uiState.update { state ->
        state.copy(members = state.members.map {
            if (it.uid == uid) it.copy(percentageText = value) else it
        })
    }

    fun saveExpense() {
        val state = _uiState.value
        val totalAmount = state.amountText.toDoubleOrNull()

        if (state.title.isBlank()) return setError("Title is required")
        if (totalAmount == null || totalAmount <= 0) return setError("Enter a valid amount")
        val included = state.members.filter { it.isIncluded }
        if (included.isEmpty()) return setError("Select at least one participant")

        val splits: List<ExpenseSplit> = when (state.splitType) {
            SplitType.EQUAL -> {
                val shares = DebtSimplifier.splitEqually(totalAmount, included.map { it.uid })
                included.map { ExpenseSplit(uid = it.uid, owedAmount = shares[it.uid] ?: 0.0) }
            }

            SplitType.EXACT -> {
                val amounts = included.associate { it.uid to (it.exactAmountText.toDoubleOrNull() ?: 0.0) }
                val sum = amounts.values.sum()
                if (Math.abs(sum - totalAmount) > 0.01) {
                    return setError("Exact amounts must add up to the total ($sum ≠ $totalAmount)")
                }
                included.map { ExpenseSplit(uid = it.uid, owedAmount = amounts[it.uid] ?: 0.0) }
            }

            SplitType.PERCENTAGE -> {
                val percentages = included.associate { it.uid to (it.percentageText.toDoubleOrNull() ?: 0.0) }
                val sumPct = percentages.values.sum()
                if (Math.abs(sumPct - 100.0) > 0.01) {
                    return setError("Percentages must add up to 100% (currently $sumPct%)")
                }
                
                val rawSplits = included.associate { it.uid to (totalAmount * (percentages[it.uid] ?: 0.0) / 100.0) }
                val baseShares = rawSplits.mapValues { DebtSimplifier.roundToCents(it.value) }
                val sumShares = baseShares.values.sum()
                val remainder = DebtSimplifier.roundToCents(totalAmount - sumShares)
                
                val finalShares = baseShares.toMutableMap()
                if (Math.abs(remainder) >= 0.01) {
                    val sign = if (remainder > 0) 0.01 else -0.01
                    val cents = Math.round(Math.abs(remainder) * 100).toInt()
                    included.take(cents).forEach { 
                        finalShares[it.uid] = DebtSimplifier.roundToCents((finalShares[it.uid] ?: 0.0) + sign)
                    }
                }

                included.map {
                    ExpenseSplit(
                        uid = it.uid,
                        owedAmount = finalShares[it.uid] ?: 0.0,
                        percentage = percentages[it.uid]
                    )
                }
            }
        }

        val expense = Expense(
            groupId = groupId,
            title = state.title.trim(),
            totalAmount = totalAmount,
            category = state.category.name,
            paidBy = state.paidByUid,
            splitType = state.splitType.name,
            splits = splits,
            createdBy = auth.currentUser?.uid.orEmpty()
        )

        _uiState.update { it.copy(isSaving = true, validationError = null) }
        viewModelScope.launch {
            expenseRepository.addExpense(expense)
                .onSuccess {
                    _uiState.update { it.copy(isSaving = false, saveSuccess = true) }
                }
                .onFailure { e ->
                    _uiState.update { it.copy(isSaving = false, validationError = e.message) }
                }
        }
    }

    private fun setError(message: String) {
        _uiState.update { it.copy(validationError = message) }
    }
}
