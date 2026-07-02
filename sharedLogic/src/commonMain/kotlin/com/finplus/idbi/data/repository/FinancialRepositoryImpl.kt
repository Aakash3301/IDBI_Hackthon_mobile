package com.finplus.idbi.data.repository

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.network.safeApiCall
import com.finplus.idbi.data.remote.FinPlusApi
import com.finplus.idbi.data.remote.dto.*
import com.finplus.idbi.domain.model.*
import com.finplus.idbi.domain.repository.FinancialRepository
import kotlinx.coroutines.flow.Flow

class FinancialRepositoryImpl(
    private val api: FinPlusApi
) : FinancialRepository {

    override fun getFinancialHealth(): Flow<Resource<FinancialHealth>> = safeApiCall {
        api.getFinancialHealth().toDomain()
    }

    override fun getRecentTransactions(): Flow<Resource<List<Transaction>>> = safeApiCall {
        api.getRecentTransactions().map { it.toDomain() }
    }

    override fun getSpendingAnalytics(): Flow<Resource<List<Transaction>>> = safeApiCall {
        api.getSpendingAnalytics().map { it.toDomain() }
    }

    override fun getSavingsGoals(): Flow<Resource<List<SavingGoal>>> = safeApiCall {
        api.getSavingsGoals().map { it.toDomain() }
    }

    override fun addSavingsGoal(goal: SavingGoal): Flow<Resource<SavingGoal>> = safeApiCall {
        val requestDto = AddGoalRequestDto(
            title = goal.title,
            category = goal.category,
            targetAmount = goal.targetAmount,
            currentAmount = goal.currentAmount,
            targetDate = goal.targetDate,
            iconName = goal.iconName
        )
        api.addSavingsGoal(requestDto).toDomain()
    }

    override fun calculateLoanAffordability(
        monthlyIncome: Double,
        existingEmi: Double,
        proposedLoan: Double
    ): Flow<Resource<LoanAffordabilityResult>> = safeApiCall {
        val requestDto = LoanAffordabilityRequestDto(monthlyIncome, existingEmi, proposedLoan)
        api.calculateLoanAffordability(requestDto).toDomain()
    }

    override fun sendChatMessage(
        message: String,
        history: List<ChatMessage>
    ): Flow<Resource<ChatMessage>> = safeApiCall {
        val requestDto = ChatRequestDto(
            message = message,
            history = history.map { it.toDto() }
        )
        api.sendChatMessage(requestDto).toDomain()
    }
}
