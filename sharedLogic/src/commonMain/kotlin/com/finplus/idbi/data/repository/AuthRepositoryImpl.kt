package com.finplus.idbi.data.repository

import com.finplus.idbi.core.network.Resource
import com.finplus.idbi.core.network.safeApiCall
import com.finplus.idbi.data.remote.FinPlusApi
import com.finplus.idbi.data.remote.dto.OtpAuthRequestDto
import com.finplus.idbi.data.remote.dto.PhoneAuthRequestDto
import com.finplus.idbi.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class AuthRepositoryImpl(
    private val api: FinPlusApi
) : AuthRepository {
    
    override fun verifyPhone(phone: String): Flow<Resource<Boolean>> = safeApiCall {
       // api.verifyPhone(PhoneAuthRequestDto(phone)).success
        true
    }

    override fun verifyOtp(otp: String): Flow<Resource<Boolean>> = safeApiCall {
       // api.verifyOtp(OtpAuthRequestDto(otp)).success
        if (otp.equals("123456"))
             true
        else
            false
    }

    override fun logout(): Flow<Resource<Unit>> = safeApiCall {
        // In a real app we'd clear local tokens and hit a logout endpoint
        Unit
    }
}
