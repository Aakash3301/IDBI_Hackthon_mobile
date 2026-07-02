package com.finplus.idbi.domain.usecase

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.domain.model.*
import com.finplus.idbi.domain.repository.FinancialRepository
import kotlinx.coroutines.flow.Flow

class GetFinancialHealthUseCase(private val repository: FinancialRepository) {
    operator fun invoke(): Flow<Resource<FinancialHealth>> {
        return repository.getFinancialHealth()
    }
}

class GetRecentTransactionsUseCase(private val repository: FinancialRepository) {
    operator fun invoke(): Flow<Resource<List<Transaction>>> {
        return repository.getRecentTransactions()
    }
}

class GetSpendingAnalyticsUseCase(private val repository: FinancialRepository) {
    operator fun invoke(): Flow<Resource<List<Transaction>>> {
        return repository.getSpendingAnalytics()
    }
}

class GetSavingsGoalsUseCase(private val repository: FinancialRepository) {
    operator fun invoke(): Flow<Resource<List<SavingGoal>>> {
        return repository.getSavingsGoals()
    }
}

class AddSavingsGoalUseCase(private val repository: FinancialRepository) {
    operator fun invoke(goal: SavingGoal): Flow<Resource<SavingGoal>> {
        return repository.addSavingsGoal(goal)
    }
}

class CalculateLoanAffordabilityUseCase(private val repository: FinancialRepository) {
    operator fun invoke(
        monthlyIncome: Double,
        existingEmi: Double,
        proposedLoan: Double
    ): Flow<Resource<LoanAffordabilityResult>> {
        return repository.calculateLoanAffordability(monthlyIncome, existingEmi, proposedLoan)
    }
}

class SendChatMessageUseCase(private val repository: FinancialRepository) {
    operator fun invoke(
        message: String,
        history: List<ChatMessage>
    ): Flow<Resource<ChatMessage>> {
        return repository.sendChatMessage(message, history)
    }
}
