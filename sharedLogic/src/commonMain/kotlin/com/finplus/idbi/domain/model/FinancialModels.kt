package com.finplus.idbi.domain.model

data class FinancialHealth(
    val score: Int,
    val rating: String,
    val savingsRate: Double,
    val debtToIncomeRatio: Double,
    val scoreBreakdown: List<ScoreFactor>,
    val recommendations: List<String>
)

data class ScoreFactor(
    val title: String,
    val scoreImpact: Int,
    val isPositive: Boolean,
    val description: String
)

data class Transaction(
    val id: String,
    val title: String,
    val category: String,
    val amount: Double,
    val date: String,
    val type: String // "INCOME" or "EXPENSE"
)

data class SavingGoal(
    val id: String,
    val title: String,
    val category: String,
    val targetAmount: Double,
    val currentAmount: Double,
    val targetDate: String,
    val iconName: String
) {
    val progress: Float
        get() = if (targetAmount > 0) (currentAmount / targetAmount).toFloat() else 0f
}

data class LoanAffordabilityResult(
    val status: String, // "APPROVED", "WARNING", "REJECTED"
    val maxAffordableEmi: Double,
    val currentDti: Double,
    val projectedDti: Double,
    val message: String
)

data class ChatMessage(
    val id: String,
    val content: String,
    val isUser: Boolean,
    val timestamp: Long
)
