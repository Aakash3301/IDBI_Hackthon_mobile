package com.finplus.idbi.di

import com.finplus.idbi.presentation.*
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel { AuthViewModel(get()) }
    viewModel { DashboardViewModel(get()) }
    viewModel { AnalyticsViewModel(get()) }
    viewModel { GoalsViewModel(get()) }
    viewModel { LoanViewModel(get()) }
    viewModel { AiAssistantViewModel(get()) }
}
