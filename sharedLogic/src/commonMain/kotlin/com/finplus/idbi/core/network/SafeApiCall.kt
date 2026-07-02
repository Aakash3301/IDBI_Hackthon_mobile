package com.finplus.idbi.core.network

import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

sealed interface Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>
    data class Error(val exception: Throwable, val message: String? = null) : Resource<Nothing>
    object Loading : Resource<Nothing>
}

inline fun <T> safeApiCall(crossinline apiCall: suspend () -> T): Flow<Resource<T>> = flow {
    emit(Resource.Loading)
    try {
        val result = apiCall()
        emit(Resource.Success(result))
    } catch (e: Exception) {
        emit(Resource.Error(e, e.message ?: "An unexpected error occurred"))
    }
}

suspend inline fun <reified T> HttpResponse.toResource(
    crossinline parseSuccess: suspend (String) -> T
): Resource<T> {
    return try {
        if (status.isSuccess()) {
            val bodyText = bodyAsText()
            Resource.Success(parseSuccess(bodyText))
        } else {
            Resource.Error(
                exception = Exception("Server returned code ${status.value}"),
                message = "Error code: ${status.value}. ${status.description}"
            )
        }
    } catch (e: Exception) {
        Resource.Error(e, e.message ?: "Failed to parse server response")
    }
}
