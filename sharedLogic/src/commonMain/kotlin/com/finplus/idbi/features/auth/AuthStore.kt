package com.finplus.idbi.features.auth

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.redux.MviAction
import com.finplus.idbi.core.redux.MviIntent
import com.finplus.idbi.core.redux.MviState
import com.finplus.idbi.core.redux.Store
import com.finplus.idbi.domain.usecase.LogoutUseCase
import com.finplus.idbi.domain.usecase.VerifyOtpUseCase
import com.finplus.idbi.domain.usecase.VerifyPhoneUseCase

data class AuthState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val phone: String = "",
    val error: String? = null
) : MviState

sealed interface AuthIntent : MviIntent {
    data class SendOtp(val phone: String) : AuthIntent
    data class VerifyOtp(val otp: String) : AuthIntent
    object Logout : AuthIntent
}

sealed interface AuthAction : MviAction {
    data class DoSendOtp(val phone: String) : AuthAction
    data class DoVerifyOtp(val otp: String) : AuthAction
    object DoLogout : AuthAction
}

class AuthStore(
    private val verifyPhoneUseCase: VerifyPhoneUseCase,
    private val verifyOtpUseCase: VerifyOtpUseCase,
    private val logoutUseCase: LogoutUseCase
) : Store<AuthState, AuthIntent, AuthAction>(AuthState()) {

    override fun handleIntent(intent: AuthIntent, currentState: AuthState): AuthAction {
        return when (intent) {
            is AuthIntent.SendOtp -> AuthAction.DoSendOtp(intent.phone)
            is AuthIntent.VerifyOtp -> AuthAction.DoVerifyOtp(intent.otp)
            is AuthIntent.Logout -> AuthAction.DoLogout
        }
    }

    override suspend fun executeAction(action: AuthAction) {
        when (action) {
            is AuthAction.DoSendOtp -> {
                verifyPhoneUseCase(action.phone).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> updateState { it.copy(isLoading = true, error = null) }
                        is Resource.Success -> updateState { it.copy(isLoading = false, phone = action.phone) }
                        is Resource.Error -> updateState { it.copy(isLoading = false, error = resource.message) }
                    }
                }
            }
            is AuthAction.DoVerifyOtp -> {
                verifyOtpUseCase(action.otp).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> updateState { it.copy(isLoading = true, error = null) }
                        is Resource.Success -> {
                            if (resource.data) {
                                updateState { it.copy(isLoading = false, isLoggedIn = true) }
                            } else {
                                updateState { it.copy(isLoading = false, error = "Invalid OTP.") }
                            }
                        }
                        is Resource.Error -> updateState { it.copy(isLoading = false, error = resource.message) }
                    }
                }
            }
            is AuthAction.DoLogout -> {
                logoutUseCase().collect { resource ->
                    when (resource) {
                        is Resource.Loading -> updateState { it.copy(isLoading = true, error = null) }
                        is Resource.Success -> updateState { it.copy(isLoading = false, isLoggedIn = false, phone = "", error = null) }
                        is Resource.Error -> updateState { it.copy(isLoading = false, error = resource.message) }
                    }
                }
            }
        }
    }
}
