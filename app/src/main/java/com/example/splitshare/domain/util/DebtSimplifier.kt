package com.example.splitshare.domain.util

import com.example.splitshare.data.model.Expense
import com.example.splitshare.data.model.Settlement
import kotlin.math.abs
import kotlin.math.min

/**
 * A single suggested payment: [from] should pay [amount] to [to] to help
 * settle the group's debts.
 */
data class SimplifiedTransaction(
    val from: String,   // uid of debtor
    val to: String,     // uid of creditor
    val amount: Double
)

data class MemberBalance(
    val uid: String,
    val totalPaid: Double,
    val totalOwed: Double,
    val netBalance: Double
)

/**
 * Pure, side-effect-free domain logic — no Firestore/Android dependencies,
 * fully unit-testable.
 */
object DebtSimplifier {

    /**
     * @param expenses all expenses in the group
     * @param settlements all recorded "settle up" payments in the group
     * @return map of uid -> MemberBalance
     */
    fun computeMemberBalances(
        expenses: List<Expense>,
        settlements: List<Settlement>,
        memberIds: List<String>
    ): Map<String, MemberBalance> {
        val paidMap = mutableMapOf<String, Double>()
        val owedMap = mutableMapOf<String, Double>()

        // Initialize for all known members
        memberIds.forEach {
            paidMap[it] = 0.0
            owedMap[it] = 0.0
        }

        for (expense in expenses) {
            paidMap[expense.paidBy] = (paidMap[expense.paidBy] ?: 0.0) + expense.totalAmount
            for (split in expense.splits) {
                owedMap[split.uid] = (owedMap[split.uid] ?: 0.0) + split.owedAmount
            }
        }

        for (settlement in settlements) {
            // A settlement: fromUid paid toUid.
            // fromUid's "paid" goes up (they paid back debt)
            // toUid's "owed" goes up (they received money that was owed to them)
            // OR we can think of it as decreasing their net debt.
            // Splitwise usually treats settlements as a separate category,
            // but for net balance:
            paidMap[settlement.fromUid] = (paidMap[settlement.fromUid] ?: 0.0) + settlement.amount
            owedMap[settlement.toUid] = (owedMap[settlement.toUid] ?: 0.0) + settlement.amount
        }

        return memberIds.associateWith { uid ->
            val paid = roundToCents(paidMap[uid] ?: 0.0)
            val owed = roundToCents(owedMap[uid] ?: 0.0)
            MemberBalance(
                uid = uid,
                totalPaid = paid,
                totalOwed = owed,
                netBalance = roundToCents(paid - owed)
            )
        }
    }

    /**
     * Greedy min-cash-flow simplification.
     * Time complexity: O(n^2) where n = number of members with non-zero balance —
     * trivial for typical group sizes (<100 members).
     */
    fun simplifyDebts(netBalances: Map<String, Double>): List<SimplifiedTransaction> {
        // Use a small epsilon so we don't generate "pay $0.00" transactions
        // from floating point residue.
        val epsilon = 0.01

        data class MutableBalance(val uid: String, var amount: Double)

        val creditors = netBalances
            .filter { it.value > epsilon }
            .map { MutableBalance(it.key, it.value) }
            .toMutableList()

        val debtors = netBalances
            .filter { it.value < -epsilon }
            .map { MutableBalance(it.key, -it.value) } // store as positive "amount owed"
            .toMutableList()

        val transactions = mutableListOf<SimplifiedTransaction>()

        while (creditors.isNotEmpty() && debtors.isNotEmpty()) {
            // Always match the biggest creditor with the biggest debtor —
            // this is what keeps the transaction count low in practice.
            creditors.sortByDescending { it.amount }
            debtors.sortByDescending { it.amount }

            val creditor = creditors.first()
            val debtor = debtors.first()

            val settledAmount = min(creditor.amount, debtor.amount)
            transactions.add(
                SimplifiedTransaction(
                    from = debtor.uid,
                    to = creditor.uid,
                    amount = roundToCents(settledAmount)
                )
            )

            creditor.amount -= settledAmount
            debtor.amount -= settledAmount

            if (creditor.amount < epsilon) creditors.removeAt(0)
            if (debtor.amount < epsilon) debtors.removeAt(0)
        }

        return transactions
    }

    fun roundToCents(value: Double): Double =
        Math.round(value * 100.0) / 100.0

    /** Convenience: split [totalAmount] equally among [participantUids], cents-safe. */
    fun splitEqually(totalAmount: Double, participantUids: List<String>): Map<String, Double> {
        require(participantUids.isNotEmpty()) { "Cannot split among zero participants" }
        val count = participantUids.size
        val baseShare = roundToCents(totalAmount / count)
        val result = participantUids.associateWith { baseShare }.toMutableMap()

        // Distribute any leftover cents (from rounding) to the first participants
        // so shares always sum exactly to totalAmount.
        val remainder = roundToCents(totalAmount - baseShare * count)
        val remainderCents = Math.round(abs(remainder) * 100).toInt()
        val sign = if (remainder < 0) -0.01 else 0.01
        participantUids.take(remainderCents).forEach { uid ->
            result[uid] = roundToCents((result[uid] ?: 0.0) + sign)
        }
        return result
    }
}
