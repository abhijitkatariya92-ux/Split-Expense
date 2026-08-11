package com.example.splitshare.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class ExpenseSplit(
    val uid: String = "",
    val owedAmount: Double = 0.0,     // how much this member owes for this expense
    val percentage: Double? = null    // only populated when splitType == PERCENTAGE
) {
    constructor() : this("", 0.0, null)
}

data class Expense(
    @DocumentId
    val expenseId: String = "",
    val groupId: String = "",
    val title: String = "",
    val totalAmount: Double = 0.0,
    val currency: String = "USD",
    val category: String = ExpenseCategory.OTHER.name,
    val paidBy: String = "",
    @ServerTimestamp
    val date: Date? = null,
    val splitType: String = SplitType.EQUAL.name,
    val splits: List<ExpenseSplit> = emptyList(),
    val createdBy: String = "",
    @ServerTimestamp
    val createdAt: Date? = null,
    val notes: String? = null,
    val receiptImageUrl: String? = null
) {
    constructor() : this(
        "", "", "", 0.0, "USD", ExpenseCategory.OTHER.name, "", null,
        SplitType.EQUAL.name, emptyList(), "", null, null, null
    )
}

data class Settlement(
    @DocumentId
    val settlementId: String = "",
    val groupId: String = "",
    val fromUid: String = "",   // person who paid the settlement (was in debt)
    val toUid: String = "",     // person who received it
    val amount: Double = 0.0,
    @ServerTimestamp
    val date: Date? = null,
    val note: String? = null,
    val createdBy: String = ""
) {
    constructor() : this("", "", "", "", 0.0, null, null, "")
}
