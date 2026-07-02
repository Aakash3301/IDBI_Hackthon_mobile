package com.finplus.idbi.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class FinancialHealthDto(
    val score: Int? = null,
    val rating: String? = null,
    val savingsRate: Double? = null,
    val debtToIncomeRatio: Double? = null,
    val scoreBreakdown: List<ScoreFactorDto>? = null,
    val recommendations: List<String>? = null
)

@Serializable
data class ScoreFactorDto(
    val title: String? = null,
    val scoreImpact: Int? = null,
    val isPositive: Boolean? = null,
    val description: String? = null
)

@Serializable
data class TransactionDto(
    val id: String? = null,
    val title: String? = null,
    val category: String? = null,
    val amount: Double? = null,
    val date: String? = null,
    val type: String? = null
)

@Serializable
data class SavingGoalDto(
    val id: String? = null,
    val title: String? = null,
    val category: String? = null,
    val targetAmount: Double? = null,
    val currentAmount: Double? = null,
    val targetDate: String? = null,
    val iconName: String? = null
)

@Serializable
data class LoanAffordabilityResultDto(
    val status: String? = null,
    val maxAffordableEmi: Double? = null,
    val currentDti: Double? = null,
    val projectedDti: Double? = null,
    val message: String? = null
)

@Serializable
data class ChatMessageDto(
    val id: String? = null,
    val content: String? = null,
    val isUser: Boolean? = null,
    val timestamp: Long? = null
)

@Serializable
data class AddGoalRequestDto(
    val title: String,
    val category: String,
    val targetAmount: Double,
    val currentAmount: Double,
    val targetDate: String,
    val iconName: String
)

@Serializable
data class LoanAffordabilityRequestDto(
    val monthlyIncome: Double,
    val existingEmi: Double,
    val proposedLoan: Double
)

@Serializable
data class ChatRequestDto(
    val message: String,
    val history: List<ChatMessageDto>
)

@Serializable
data class PhoneAuthRequestDto(
    val phone: String
)

@Serializable
data class OtpAuthRequestDto(
    val otp: String
)

@Serializable
data class AuthResponseDto(
    val success: Boolean,
    val token: String? = null,
    val message: String? = null
)
