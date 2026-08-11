package com.example.splitshare.data.repository

import com.example.splitshare.data.model.Expense
import com.example.splitshare.data.model.Settlement
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {

    /** Live stream of all expenses in a group, ordered by date desc. */
    fun observeExpenses(groupId: String): Flow<List<Expense>>

    /** Live stream of all settlements in a group. */
    fun observeSettlements(groupId: String): Flow<List<Settlement>>

    suspend fun addExpense(expense: Expense): Result<String>

    suspend fun updateExpense(expense: Expense): Result<Unit>

    suspend fun deleteExpense(groupId: String, expenseId: String): Result<Unit>

    suspend fun recordSettlement(settlement: Settlement): Result<String>
}
