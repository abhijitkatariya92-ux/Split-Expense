package com.example.splitshare.domain.usecase

import com.example.splitshare.data.repository.ExpenseRepository
import com.example.splitshare.data.repository.GroupRepository
import com.example.splitshare.domain.util.DebtSimplifier
import com.example.splitshare.domain.util.MemberBalance
import com.example.splitshare.domain.util.SimplifiedTransaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import javax.inject.Inject

data class GroupBalanceResult(
    val memberBalances: Map<String, MemberBalance>,
    val suggestedSettlements: List<SimplifiedTransaction>
)

/**
 * Combines the live expenses + settlements streams for a group and derives
 * net balances and the simplified settle-up suggestions. Because this
 * subscribes to two Firestore listeners via [ExpenseRepository], every
 * remote change (from any group member, any device) re-emits automatically —
 * this is the "real-time balances" requirement.
 */
class CalculateGroupBalancesUseCase @Inject constructor(
    private val expenseRepository: ExpenseRepository,
    private val groupRepository: GroupRepository
) {
    operator fun invoke(groupId: String): Flow<GroupBalanceResult> {
        val membersFlow = groupRepository.observeMembers(groupId)
        val expensesFlow = expenseRepository.observeExpenses(groupId)
        val settlementsFlow = expenseRepository.observeSettlements(groupId)

        return combine(membersFlow, expensesFlow, settlementsFlow) { members, expenses, settlements ->
            val memberIds = members.map { it.uid }
            val memberBalances = DebtSimplifier.computeMemberBalances(expenses, settlements, memberIds)
            val netBalances = memberBalances.mapValues { it.value.netBalance }
            val suggested = DebtSimplifier.simplifyDebts(netBalances)
            GroupBalanceResult(memberBalances, suggested)
        }
    }
}
