package com.finplus.idbi.features.aiassistant

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.redux.MviAction
import com.finplus.idbi.core.redux.MviIntent
import com.finplus.idbi.core.redux.MviState
import com.finplus.idbi.core.redux.Store
import com.finplus.idbi.domain.model.ChatMessage
import com.finplus.idbi.domain.usecase.SendChatMessageUseCase

data class AiAssistantState(
    val messages: List<ChatMessage> = emptyList(),
    val isTyping: Boolean = false,
    val error: String? = null
) : MviState

sealed interface AiAssistantIntent : MviIntent {
    data class SendMessage(val text: String) : AiAssistantIntent
}

sealed interface AiAssistantAction : MviAction {
    data class DoSendMessage(val text: String) : AiAssistantAction
}

class AiAssistantStore(
    private val sendChatMessageUseCase: SendChatMessageUseCase
) : Store<AiAssistantState, AiAssistantIntent, AiAssistantAction>(
    AiAssistantState(
        messages = listOf(
            ChatMessage("0", "Hello! I am FinPulse AI. How can I help you with your finances today?", false, 0L)
        )
    )
) {

    override fun handleIntent(intent: AiAssistantIntent, currentState: AiAssistantState): AiAssistantAction {
        return when (intent) {
            is AiAssistantIntent.SendMessage -> AiAssistantAction.DoSendMessage(intent.text)
        }
    }

    override suspend fun executeAction(action: AiAssistantAction) {
        when (action) {
            is AiAssistantAction.DoSendMessage -> {
                // Instantly append user message
                val userMsg = ChatMessage(
                    id = "u-${kotlin.random.Random.nextInt()}",
                    content = action.text,
                    isUser = true,
                    timestamp = 0L // use actual timestamp in real app
                )
                
                val currentHistory = state.value.messages
                val newMessages = currentHistory + userMsg
                updateState { it.copy(messages = newMessages, isTyping = true, error = null) }

                sendChatMessageUseCase(action.text, currentHistory).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> { /* already handled typing state */ }
                        is Resource.Success -> {
                            val finalMessages = state.value.messages + resource.data
                            updateState { it.copy(messages = finalMessages, isTyping = false) }
                        }
                        is Resource.Error -> {
                            updateState { it.copy(isTyping = false, error = resource.message) }
                        }
                    }
                }
            }
        }
    }
}
