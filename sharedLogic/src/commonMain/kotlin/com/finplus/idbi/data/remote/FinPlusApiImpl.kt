package com.finplus.idbi.data.remote

import com.finplus.idbi.data.remote.dto.*
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class FinPlusApiImpl(
    private val client: HttpClient
) : FinPlusApi {
    
    // Base URL is configured in the HttpClient injection
    
    override suspend fun verifyPhone(request: PhoneAuthRequestDto): AuthResponseDto {
        return client.post("/api/v1/auth/verifyPhone") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    override suspend fun verifyOtp(request: OtpAuthRequestDto): AuthResponseDto {
        return client.post("/api/v1/auth/verifyOtp") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    override suspend fun getFinancialHealth(): FinancialHealthDto {
        return client.get("/api/v1/financial/health").body()
    }

    override suspend fun getRecentTransactions(): List<TransactionDto> {
        return client.get("/api/v1/financial/transactions").body()
    }

    override suspend fun getSpendingAnalytics(): List<TransactionDto> {
        return client.get("/api/v1/financial/analytics").body()
    }

    override suspend fun getSavingsGoals(): List<SavingGoalDto> {
        return client.get("/api/v1/financial/goals").body()
    }

    override suspend fun addSavingsGoal(request: AddGoalRequestDto): SavingGoalDto {
        return client.post("/api/v1/financial/goals") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    override suspend fun calculateLoanAffordability(request: LoanAffordabilityRequestDto): LoanAffordabilityResultDto {
        return client.post("/api/v1/financial/loan/affordability") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    override suspend fun sendChatMessage(request: ChatRequestDto): ChatMessageDto {
        return client.post("/api/v1/ai/chat") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }
}
