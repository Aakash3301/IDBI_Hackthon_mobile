package com.finplus.idbi.features.goals

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.redux.MviAction
import com.finplus.idbi.core.redux.MviIntent
import com.finplus.idbi.core.redux.MviState
import com.finplus.idbi.core.redux.Store
import com.finplus.idbi.domain.model.SavingGoal
import com.finplus.idbi.domain.usecase.AddSavingsGoalUseCase
import com.finplus.idbi.domain.usecase.GetSavingsGoalsUseCase

data class GoalsState(
    val isLoading: Boolean = false,
    val goals: List<SavingGoal> = emptyList(),
    val error: String? = null
) : MviState

sealed interface GoalsIntent : MviIntent {
    object LoadGoals : GoalsIntent
    data class AddNewGoal(
        val title: String, 
        val targetAmount: Double, 
        val targetDate: String, 
        val category: String
    ) : GoalsIntent
}

sealed interface GoalsAction : MviAction {
    object DoLoadGoals : GoalsAction
    data class DoAddGoal(val goal: SavingGoal) : GoalsAction
}

class GoalsStore(
    private val getSavingsGoalsUseCase: GetSavingsGoalsUseCase,
    private val addSavingsGoalUseCase: AddSavingsGoalUseCase
) : Store<GoalsState, GoalsIntent, GoalsAction>(GoalsState()) {

    override fun handleIntent(intent: GoalsIntent, currentState: GoalsState): GoalsAction {
        return when (intent) {
            is GoalsIntent.LoadGoals -> GoalsAction.DoLoadGoals
            is GoalsIntent.AddNewGoal -> {
                val newGoal = SavingGoal(
                    id = "", // Will be assigned by backend
                    title = intent.title,
                    category = intent.category,
                    targetAmount = intent.targetAmount,
                    currentAmount = 0.0,
                    targetDate = intent.targetDate,
                    iconName = intent.category // Map category to icon
                )
                GoalsAction.DoAddGoal(newGoal)
            }
        }
    }

    override suspend fun executeAction(action: GoalsAction) {
        when (action) {
            is GoalsAction.DoLoadGoals -> {
                getSavingsGoalsUseCase().collect { resource ->
                    when (resource) {
                        is Resource.Loading -> updateState { it.copy(isLoading = true, error = null) }
                        is Resource.Success -> updateState { it.copy(isLoading = false, goals = resource.data) }
                        is Resource.Error -> updateState { it.copy(isLoading = false, error = resource.message) }
                    }
                }
            }
            is GoalsAction.DoAddGoal -> {
                addSavingsGoalUseCase(action.goal).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> updateState { it.copy(isLoading = true, error = null) }
                        is Resource.Success -> {
                            val updatedGoals = state.value.goals.toMutableList().apply { add(resource.data) }
                            updateState { it.copy(isLoading = false, goals = updatedGoals) }
                        }
                        is Resource.Error -> updateState { it.copy(isLoading = false, error = resource.message) }
                    }
                }
            }
        }
    }
}
