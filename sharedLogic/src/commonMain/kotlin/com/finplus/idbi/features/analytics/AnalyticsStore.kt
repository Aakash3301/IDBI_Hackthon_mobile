package com.finplus.idbi.features.analytics

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.redux.MviAction
import com.finplus.idbi.core.redux.MviIntent
import com.finplus.idbi.core.redux.MviState
import com.finplus.idbi.core.redux.Store
import com.finplus.idbi.domain.model.Transaction
import com.finplus.idbi.domain.usecase.GetSpendingAnalyticsUseCase

data class AnalyticsState(
    val isLoading: Boolean = false,
    val transactions: List<Transaction> = emptyList(),
    val error: String? = null,
    val selectedFilter: String = "1M" // 1W, 1M, 3M, 6M, 1Y
) : MviState

sealed interface AnalyticsIntent : MviIntent {
    object LoadAnalytics : AnalyticsIntent
    data class ChangeFilter(val filter: String) : AnalyticsIntent
}

sealed interface AnalyticsAction : MviAction {
    object DoLoadAnalytics : AnalyticsAction
    data class DoChangeFilter(val filter: String) : AnalyticsAction
}

class AnalyticsStore(
    private val getSpendingAnalyticsUseCase: GetSpendingAnalyticsUseCase
) : Store<AnalyticsState, AnalyticsIntent, AnalyticsAction>(AnalyticsState()) {

    override fun handleIntent(intent: AnalyticsIntent, currentState: AnalyticsState): AnalyticsAction {
        return when (intent) {
            is AnalyticsIntent.LoadAnalytics -> AnalyticsAction.DoLoadAnalytics
            is AnalyticsIntent.ChangeFilter -> AnalyticsAction.DoChangeFilter(intent.filter)
        }
    }

    override suspend fun executeAction(action: AnalyticsAction) {
        when (action) {
            is AnalyticsAction.DoLoadAnalytics -> {
                getSpendingAnalyticsUseCase().collect { resource ->
                    when (resource) {
                        is Resource.Loading -> updateState { it.copy(isLoading = true, error = null) }
                        is Resource.Success -> updateState { it.copy(isLoading = false, transactions = resource.data) }
                        is Resource.Error -> updateState { it.copy(isLoading = false, error = resource.message) }
                    }
                }
            }
            is AnalyticsAction.DoChangeFilter -> {
                updateState { it.copy(selectedFilter = action.filter) }
                // Re-trigger load to simulate fetching new data for the selected period
                executeAction(AnalyticsAction.DoLoadAnalytics)
            }
        }
    }
}
