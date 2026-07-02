package com.finplus.idbi.domain.repository

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.domain.model.*
import kotlinx.coroutines.flow.Flow

interface FinancialRepository {
    fun getFinancialHealth(): Flow<Resource<FinancialHealth>>
    fun getRecentTransactions(): Flow<Resource<List<Transaction>>>
    fun getSpendingAnalytics(): Flow<Resource<List<Transaction>>>
    fun getSavingsGoals(): Flow<Resource<List<SavingGoal>>>
    fun addSavingsGoal(goal: SavingGoal): Flow<Resource<SavingGoal>>
    fun calculateLoanAffordability(monthlyIncome: Double, existingEmi: Double, proposedLoan: Double): Flow<Resource<LoanAffordabilityResult>>
    fun sendChatMessage(message: String, history: List<ChatMessage>): Flow<Resource<ChatMessage>>
}
