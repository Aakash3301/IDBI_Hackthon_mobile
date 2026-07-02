package com.finplus.idbi.core.redux

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

interface MviState
interface MviIntent
interface MviAction

abstract class Store<S : MviState, I : MviIntent, A : MviAction>(
    initialState: S
) {
    protected val storeScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<S> = _state.asStateFlow()

    fun dispatch(intent: I) {
        val action = handleIntent(intent, _state.value)
        if (action != null) {
            storeScope.launch {
                executeAction(action)
            }
        }
    }

    protected fun updateState(reducer: (S) -> S) {
        _state.update(reducer)
    }

    // Maps Intent -> Action (User interactions map to async or sync side effects)
    protected abstract fun handleIntent(intent: I, currentState: S): A?

    // Processes Action and updates state (using reducer)
    protected abstract suspend fun executeAction(action: A)
}
