package com.finplus.idbi.features.loan

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.redux.MviAction
import com.finplus.idbi.core.redux.MviIntent
import com.finplus.idbi.core.redux.MviState
import com.finplus.idbi.core.redux.Store
import com.finplus.idbi.domain.model.LoanAffordabilityResult
import com.finplus.idbi.domain.usecase.CalculateLoanAffordabilityUseCase

data class LoanState(
    val monthlyIncome: Double = 0.0,
    val existingEmi: Double = 0.0,
    val proposedLoan: Double = 0.0,
    val isLoading: Boolean = false,
    val result: LoanAffordabilityResult? = null,
    val error: String? = null
) : MviState

sealed interface LoanIntent : MviIntent {
    data class UpdateInputs(val income: Double, val existingEmi: Double, val proposedLoan: Double) : LoanIntent
    object CalculateAffordability : LoanIntent
}

sealed interface LoanAction : MviAction {
    data class DoUpdateInputs(val income: Double, val existingEmi: Double, val proposedLoan: Double) : LoanAction
    object DoCalculate : LoanAction
}

class LoanStore(
    private val calculateLoanAffordabilityUseCase: CalculateLoanAffordabilityUseCase
) : Store<LoanState, LoanIntent, LoanAction>(LoanState()) {

    override fun handleIntent(intent: LoanIntent, currentState: LoanState): LoanAction {
        return when (intent) {
            is LoanIntent.UpdateInputs -> LoanAction.DoUpdateInputs(intent.income, intent.existingEmi, intent.proposedLoan)
            is LoanIntent.CalculateAffordability -> LoanAction.DoCalculate
        }
    }

    override suspend fun executeAction(action: LoanAction) {
        when (action) {
            is LoanAction.DoUpdateInputs -> {
                updateState { 
                    it.copy(
                        monthlyIncome = action.income,
                        existingEmi = action.existingEmi,
                        proposedLoan = action.proposedLoan,
                        result = null // clear result when inputs change
                    ) 
                }
            }
            is LoanAction.DoCalculate -> {
                calculateLoanAffordabilityUseCase(
                    state.value.monthlyIncome,
                    state.value.existingEmi,
                    state.value.proposedLoan
                ).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> updateState { it.copy(isLoading = true, error = null) }
                        is Resource.Success -> updateState { it.copy(isLoading = false, result = resource.data) }
                        is Resource.Error -> updateState { it.copy(isLoading = false, error = resource.message) }
                    }
                }
            }
        }
    }
}
