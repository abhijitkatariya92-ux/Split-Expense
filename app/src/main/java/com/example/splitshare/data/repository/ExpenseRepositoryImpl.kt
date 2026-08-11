package com.example.splitshare.data.repository

import com.example.splitshare.data.model.Expense
import com.example.splitshare.data.model.Settlement
import com.example.splitshare.data.remote.FirestoreCollections.EXPENSES
import com.example.splitshare.data.remote.FirestoreCollections.GROUPS
import com.example.splitshare.data.remote.FirestoreCollections.SETTLEMENTS
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpenseRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth
) : ExpenseRepository {

    private val isMockMode by lazy {
        try {
            auth.app.options.apiKey == "REPLACE_ME" || auth.app.options.apiKey.isBlank()
        } catch (e: Exception) {
            true
        }
    }

    // Mock storage for expenses and settlements
    private val mockExpenses = MutableStateFlow<Map<String, List<Expense>>>(emptyMap())
    private val mockSettlements = MutableStateFlow<Map<String, List<Settlement>>>(emptyMap())

    private fun expensesCollection(groupId: String) =
        firestore.collection(GROUPS).document(groupId).collection(EXPENSES)

    private fun settlementsCollection(groupId: String) =
        firestore.collection(GROUPS).document(groupId).collection(SETTLEMENTS)

    override fun observeExpenses(groupId: String): Flow<List<Expense>> = if (isMockMode) {
        mockExpenses.map { it[groupId] ?: emptyList() }
    } else callbackFlow {
        // orderBy(date DESC) requires a matching Firestore index; Firestore
        // will log a console link to auto-create it on first run.
        val registration = expensesCollection(groupId)
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val expenses = snapshot?.toObjects(Expense::class.java) ?: emptyList()
                trySend(expenses)
            }
        // Cancelling the collecting coroutine automatically detaches the
        // Firestore listener — this is what makes the sync "real-time but
        // leak-free".
        awaitClose { registration.remove() }
    }

    override fun observeSettlements(groupId: String): Flow<List<Settlement>> = if (isMockMode) {
        mockSettlements.map { it[groupId] ?: emptyList() }
    } else callbackFlow {
        val registration = settlementsCollection(groupId)
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snapshot?.toObjects(Settlement::class.java) ?: emptyList())
            }
        awaitClose { registration.remove() }
    }

    override suspend fun addExpense(expense: Expense): Result<String> = runCatching {
        if (isMockMode) {
            val id = "mock-exp-${System.currentTimeMillis()}"
            val newExpense = expense.copy(expenseId = id)
            val currentList = mockExpenses.value[expense.groupId].orEmpty()
            mockExpenses.value = mockExpenses.value + (expense.groupId to (listOf(newExpense) + currentList))
            id
        } else {
            val docRef = expensesCollection(expense.groupId).document()
            val expenseWithId = expense.copy(expenseId = docRef.id)
            docRef.set(expenseWithId).await()
            docRef.id
        }
    }

    override suspend fun updateExpense(expense: Expense): Result<Unit> = runCatching {
        if (isMockMode) {
            Unit
        } else {
            expensesCollection(expense.groupId)
                .document(expense.expenseId)
                .set(expense)
                .await()
        }
    }

    override suspend fun deleteExpense(groupId: String, expenseId: String): Result<Unit> =
        runCatching {
            if (isMockMode) {
                Unit
            } else {
                expensesCollection(groupId).document(expenseId).delete().await()
            }
        }

    override suspend fun recordSettlement(settlement: Settlement): Result<String> = runCatching {
        if (isMockMode) {
            val id = "mock-set-${System.currentTimeMillis()}"
            val newSettlement = settlement.copy(settlementId = id)
            val currentList = mockSettlements.value[settlement.groupId].orEmpty()
            mockSettlements.value = mockSettlements.value + (settlement.groupId to (listOf(newSettlement) + currentList))
            id
        } else {
            val docRef = settlementsCollection(settlement.groupId).document()
            val settlementWithId = settlement.copy(settlementId = docRef.id)
            docRef.set(settlementWithId).await()
            docRef.id
        }
    }
}
