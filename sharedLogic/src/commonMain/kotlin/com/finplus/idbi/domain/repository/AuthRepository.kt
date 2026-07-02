package com.finplus.idbi.domain.repository

import com.finplus.idbi.core.network.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun verifyPhone(phone: String): Flow<Resource<Boolean>>
    fun verifyOtp(otp: String): Flow<Resource<Boolean>>
    fun logout(): Flow<Resource<Unit>>
}
