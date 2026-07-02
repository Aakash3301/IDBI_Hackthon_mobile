package com.finplus.idbi.domain.usecase

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class VerifyPhoneUseCase(private val repository: AuthRepository) {
    operator fun invoke(phone: String): Flow<Resource<Boolean>> {
        return repository.verifyPhone(phone)
    }
}

class VerifyOtpUseCase(private val repository: AuthRepository) {
    operator fun invoke(otp: String): Flow<Resource<Boolean>> {
        return repository.verifyOtp(otp)
    }
}

class LogoutUseCase(private val repository: AuthRepository) {
    operator fun invoke(): Flow<Resource<Unit>> {
        return repository.logout()
    }
}
