package com.finplus.idbi.data.remote.dto

import com.finplus.idbi.domain.model.*

fun FinancialHealthDto.toDomain() = FinancialHealth(
    score = score ?: 0,
    rating = rating ?: "Unknown",
    savingsRate = savingsRate ?: 0.0,
    debtToIncomeRatio = debtToIncomeRatio ?: 0.0,
    scoreBreakdown = scoreBreakdown?.map { it.toDomain() } ?: emptyList(),
    recommendations = recommendations ?: emptyList()
)

fun ScoreFactorDto.toDomain() = ScoreFactor(
    title = title ?: "",
    scoreImpact = scoreImpact ?: 0,
    isPositive = isPositive ?: true,
    description = description ?: ""
)

fun TransactionDto.toDomain() = Transaction(
    id = id ?: "",
    title = title ?: "",
    category = category ?: "",
    amount = amount ?: 0.0,
    date = date ?: "",
    type = type ?: "EXPENSE"
)

fun SavingGoalDto.toDomain() = SavingGoal(
    id = id ?: "",
    title = title ?: "",
    category = category ?: "",
    targetAmount = targetAmount ?: 0.0,
    currentAmount = currentAmount ?: 0.0,
    targetDate = targetDate ?: "",
    iconName = iconName ?: ""
)

fun SavingGoal.toDto() = SavingGoalDto(
    id = id,
    title = title,
    category = category,
    targetAmount = targetAmount,
    currentAmount = currentAmount,
    targetDate = targetDate,
    iconName = iconName
)

fun LoanAffordabilityResultDto.toDomain() = LoanAffordabilityResult(
    status = status ?: "REJECTED",
    maxAffordableEmi = maxAffordableEmi ?: 0.0,
    currentDti = currentDti ?: 0.0,
    projectedDti = projectedDti ?: 0.0,
    message = message ?: ""
)

fun ChatMessageDto.toDomain() = ChatMessage(
    id = id ?: "",
    content = content ?: "",
    isUser = isUser ?: false,
    timestamp = timestamp ?: 0L
)

fun ChatMessage.toDto() = ChatMessageDto(
    id = id,
    content = content,
    isUser = isUser,
    timestamp = timestamp
)
