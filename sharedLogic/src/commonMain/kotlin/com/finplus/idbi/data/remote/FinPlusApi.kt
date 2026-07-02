package com.finplus.idbi.data.remote

import com.finplus.idbi.data.remote.dto.*

interface FinPlusApi {
    suspend fun verifyPhone(request: PhoneAuthRequestDto): AuthResponseDto
    suspend fun verifyOtp(request: OtpAuthRequestDto): AuthResponseDto
    
    suspend fun getFinancialHealth(): FinancialHealthDto
    suspend fun getRecentTransactions(): List<TransactionDto>
    suspend fun getSpendingAnalytics(): List<TransactionDto>
    suspend fun getSavingsGoals(): List<SavingGoalDto>
    
    suspend fun addSavingsGoal(request: AddGoalRequestDto): SavingGoalDto
    suspend fun calculateLoanAffordability(request: LoanAffordabilityRequestDto): LoanAffordabilityResultDto
    suspend fun sendChatMessage(request: ChatRequestDto): ChatMessageDto
}
