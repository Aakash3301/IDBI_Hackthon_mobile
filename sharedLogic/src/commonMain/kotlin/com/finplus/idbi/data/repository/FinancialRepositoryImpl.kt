package com.finplus.idbi.data.repository

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.network.safeApiCall
import com.finplus.idbi.data.mock.MockJsonData
import com.finplus.idbi.data.remote.FinPlusApi
import com.finplus.idbi.data.remote.dto.*
import com.finplus.idbi.domain.model.*
import com.finplus.idbi.domain.repository.FinancialRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.Json

class FinancialRepositoryImpl(
    private val api: FinPlusApi
) : FinancialRepository {

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    private val activeGoals = mutableListOf<SavingGoalDto>().apply {
        addAll(json.decodeFromString<List<SavingGoalDto>>(MockJsonData.SAVINGS_GOALS_JSON))
    }
    override fun getFinancialHealth(): Flow<Resource<FinancialHealth>> = safeApiCall {
       // api.getFinancialHealth().toDomain()//real api call
        delay(600)
        val dtoList = json.decodeFromString<FinancialHealthDto>(MockJsonData.HEALTH_JSON)
        dtoList.toDomain()
    }

    override fun getRecentTransactions(): Flow<Resource<List<Transaction>>> = safeApiCall {
//        api.getRecentTransactions().map { it.toDomain() } //for real api call
        delay(600)
        val dtoList = json.decodeFromString<List<TransactionDto>>(MockJsonData.TRANSACTIONS_JSON)
        dtoList.map { it.toDomain() }
    }

    override fun getSpendingAnalytics(): Flow<Resource<List<Transaction>>> = safeApiCall {
      //  api.getSpendingAnalytics().map { it.toDomain() }
        delay(600)
        val dtoList = json.decodeFromString<List<TransactionDto>>(MockJsonData.TRANSACTIONS_JSON)
        dtoList.map { it.toDomain() }
    }

    override fun getSavingsGoals(): Flow<Resource<List<SavingGoal>>> = safeApiCall {
      //  api.getSavingsGoals().map { it.toDomain() }
        delay(600)
        activeGoals.map { it.toDomain() }
    }

    override fun addSavingsGoal(goal: SavingGoal): Flow<Resource<SavingGoal>> = safeApiCall {
//        val requestDto = AddGoalRequestDto(
//            title = goal.title,
//            category = goal.category,
//            targetAmount = goal.targetAmount,
//            currentAmount = goal.currentAmount,
//            targetDate = goal.targetDate,
//            iconName = goal.iconName
//        )
//        api.addSavingsGoal(requestDto).toDomain()
        delay(400)
        val newGoalDto = SavingGoalDto(
            id = "g${activeGoals.size + 1}",
            title = goal.title,
            category = goal.category,
            targetAmount = goal.targetAmount,
            currentAmount = goal.currentAmount,
            targetDate = goal.targetDate,
            iconName = goal.iconName
        )
        activeGoals.add(newGoalDto)
        newGoalDto.toDomain()
    }

    override fun calculateLoanAffordability(
        monthlyIncome: Double,
        existingEmi: Double,
        proposedLoan: Double
    ): Flow<Resource<LoanAffordabilityResult>> = safeApiCall {
//        val requestDto = LoanAffordabilityRequestDto(monthlyIncome, existingEmi, proposedLoan)
//        api.calculateLoanAffordability(requestDto).toDomain()
        delay(700)
        // Same calculation logic as before, but mapped to DTO first to simulate backend
        val proposedEmi = proposedLoan * 0.012
        val totalEmi = existingEmi + proposedEmi
        val currentDti = if (monthlyIncome > 0) (existingEmi / monthlyIncome) * 100 else 0.0
        val projectedDti = if (monthlyIncome > 0) (totalEmi / monthlyIncome) * 100 else 0.0

        val maxAffordableEmi = (monthlyIncome * 0.40) - existingEmi

        val (status, message) = when {
            projectedDti < 36.0 -> "APPROVED" to "Safe to proceed! Your projected DTI is well within the healthy threshold."
            projectedDti < 45.0 -> "WARNING" to "Proceed with caution. Your DTI will approach upper limits."
            else -> "REJECTED" to "Not recommended. This loan exceeds the critical 45% threshold."
        }

        val dto = LoanAffordabilityResultDto(
            status = status,
            maxAffordableEmi = if (maxAffordableEmi > 0) maxAffordableEmi else 0.0,
            currentDti = currentDti,
            projectedDti = projectedDti,
            message = message
        )
        dto.toDomain()
    }

    override fun sendChatMessage(
        message: String,
        history: List<ChatMessage>
    ): Flow<Resource<ChatMessage>> = safeApiCall {
        val requestDto = ChatRequestDto(
            message = message,
            history = history.map { it.toDto() }
        )
      //  api.sendChatMessage(requestDto).toDomain()
        delay(1000)
        val cleaned = message.lowercase().trim()
        val responseText = when {
            cleaned.contains("loan") -> "You can afford an EMI of up to ₹33,000 without impacting core living expenses."
            cleaned.contains("score") -> "Your Health Score is 82. Reduce credit utilization below 30% to improve it."
            else -> "I've analyzed your profile. Your net savings rate is 24.5%. Ask me anything specific!"
        }

        val dto = ChatMessageDto(
            id = "chat-${kotlin.random.Random.nextInt()}",
            content = responseText,
            isUser = false,
            timestamp = 1234567890L
        )
        dto.toDomain()
    }
}
