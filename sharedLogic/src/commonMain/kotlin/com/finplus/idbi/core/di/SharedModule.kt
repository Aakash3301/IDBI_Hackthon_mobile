package com.finplus.idbi.core.di

import com.finplus.idbi.data.remote.FinPlusApi
import com.finplus.idbi.data.remote.FinPlusApiImpl
import com.finplus.idbi.data.remote.createFinPlusHttpClient
import com.finplus.idbi.data.repository.AuthRepositoryImpl
import com.finplus.idbi.data.repository.FinancialRepositoryImpl
import com.finplus.idbi.domain.repository.AuthRepository
import com.finplus.idbi.domain.repository.FinancialRepository
import com.finplus.idbi.domain.usecase.*
import com.finplus.idbi.features.auth.AuthStore
import com.finplus.idbi.features.dashboard.DashboardStore
import com.finplus.idbi.features.analytics.AnalyticsStore
import com.finplus.idbi.features.goals.GoalsStore
import com.finplus.idbi.features.loan.LoanStore
import com.finplus.idbi.features.aiassistant.AiAssistantStore
import io.ktor.client.HttpClient
import org.koin.dsl.module

val sharedModule = module {
    // Network
    single<HttpClient> { createFinPlusHttpClient() }
    single<FinPlusApi> { FinPlusApiImpl(get()) }

    // Repositories
    single<FinancialRepository> { FinancialRepositoryImpl(get()) }
    single<AuthRepository> { AuthRepositoryImpl(get()) }

    // UseCases
    factory { VerifyPhoneUseCase(get()) }
    factory { VerifyOtpUseCase(get()) }
    factory { LogoutUseCase(get()) }
    
    factory { GetFinancialHealthUseCase(get()) }
    factory { GetRecentTransactionsUseCase(get()) }
    factory { GetSpendingAnalyticsUseCase(get()) }
    factory { GetSavingsGoalsUseCase(get()) }
    factory { AddSavingsGoalUseCase(get()) }
    factory { CalculateLoanAffordabilityUseCase(get()) }
    factory { SendChatMessageUseCase(get()) }

    // Stores
    factory { AuthStore(get(), get(), get()) }
    factory { DashboardStore(get(), get()) }
    factory { AnalyticsStore(get()) }
    factory { GoalsStore(get(), get()) }
    factory { LoanStore(get()) }
    factory { AiAssistantStore(get()) }
}
