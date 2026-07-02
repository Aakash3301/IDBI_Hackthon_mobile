package com.finplus.idbi.presentation

import androidx.lifecycle.ViewModel
import com.finplus.idbi.features.analytics.AnalyticsIntent
import com.finplus.idbi.features.analytics.AnalyticsStore
import com.finplus.idbi.features.auth.AuthIntent
import com.finplus.idbi.features.auth.AuthStore
import com.finplus.idbi.features.dashboard.DashboardIntent
import com.finplus.idbi.features.dashboard.DashboardStore
import com.finplus.idbi.features.goals.GoalsIntent
import com.finplus.idbi.features.goals.GoalsStore
import com.finplus.idbi.features.loan.LoanIntent
import com.finplus.idbi.features.loan.LoanStore
import com.finplus.idbi.features.aiassistant.AiAssistantIntent
import com.finplus.idbi.features.aiassistant.AiAssistantStore

class AuthViewModel(private val store: AuthStore) : ViewModel() {
    val state = store.state
    fun dispatch(intent: AuthIntent) = store.dispatch(intent)
}

class DashboardViewModel(private val store: DashboardStore) : ViewModel() {
    val state = store.state
    fun dispatch(intent: DashboardIntent) = store.dispatch(intent)
}

class AnalyticsViewModel(private val store: AnalyticsStore) : ViewModel() {
    val state = store.state
    fun dispatch(intent: AnalyticsIntent) = store.dispatch(intent)
}

class GoalsViewModel(private val store: GoalsStore) : ViewModel() {
    val state = store.state
    fun dispatch(intent: GoalsIntent) = store.dispatch(intent)
}

class LoanViewModel(private val store: LoanStore) : ViewModel() {
    val state = store.state
    fun dispatch(intent: LoanIntent) = store.dispatch(intent)
}

class AiAssistantViewModel(private val store: AiAssistantStore) : ViewModel() {
    val state = store.state
    fun dispatch(intent: AiAssistantIntent) = store.dispatch(intent)
}
