package com.finplus.idbi.features.dashboard

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.redux.MviAction
import com.finplus.idbi.core.redux.MviIntent
import com.finplus.idbi.core.redux.MviState
import com.finplus.idbi.core.redux.Store
import com.finplus.idbi.domain.model.FinancialHealth
import com.finplus.idbi.domain.model.Transaction
import com.finplus.idbi.domain.usecase.GetFinancialHealthUseCase
import com.finplus.idbi.domain.usecase.GetRecentTransactionsUseCase
import kotlinx.coroutines.flow.combine

data class DashboardState(
    val isLoading: Boolean = false,
    val financialHealth: FinancialHealth? = null,
    val recentTransactions: List<Transaction> = emptyList(),
    val error: String? = null
) : MviState

sealed interface DashboardIntent : MviIntent {
    object LoadDashboardData : DashboardIntent
}

sealed interface DashboardAction : MviAction {
    object DoLoadDashboardData : DashboardAction
}

class DashboardStore(
    private val getFinancialHealthUseCase: GetFinancialHealthUseCase,
    private val getRecentTransactionsUseCase: GetRecentTransactionsUseCase
) : Store<DashboardState, DashboardIntent, DashboardAction>(DashboardState()) {

    override fun handleIntent(intent: DashboardIntent, currentState: DashboardState): DashboardAction {
        return when (intent) {
            is DashboardIntent.LoadDashboardData -> DashboardAction.DoLoadDashboardData
        }
    }

    override suspend fun executeAction(action: DashboardAction) {
        when (action) {
            is DashboardAction.DoLoadDashboardData -> {
                combine(
                    getFinancialHealthUseCase(),
                    getRecentTransactionsUseCase()
                ) { healthRes, transRes ->
                    Pair(healthRes, transRes)
                }.collect { (healthRes, transRes) ->
                    val isLoading = healthRes is Resource.Loading || transRes is Resource.Loading
                    var errorMsg: String? = null
                    if (healthRes is Resource.Error) errorMsg = healthRes.message
                    if (transRes is Resource.Error) errorMsg = transRes.message

                    val health = if (healthRes is Resource.Success) healthRes.data else state.value.financialHealth
                    val transactions = if (transRes is Resource.Success) transRes.data else state.value.recentTransactions

                    updateState {
                        it.copy(
                            isLoading = isLoading,
                            financialHealth = health,
                            recentTransactions = transactions,
                            error = errorMsg
                        )
                    }
                }
            }
        }
    }
}
