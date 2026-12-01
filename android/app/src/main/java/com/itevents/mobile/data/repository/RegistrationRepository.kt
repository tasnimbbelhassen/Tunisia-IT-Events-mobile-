
package com.itevents.mobile.data.repository

import com.itevents.mobile.data.api.RetrofitClient
import com.itevents.mobile.data.model.RegistrationResponse

class RegistrationRepository {

    private val registrationApi = RetrofitClient.registrationApi

    suspend fun getMyRegistrations():
            Result<List<RegistrationResponse>> {
        return try {
            val response = registrationApi.getMyRegistrations()

            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(
                    Exception(response.errorBody()?.string() ?: response.message())
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun registerForEvent(eventId: Long):
            Result<RegistrationResponse> {
        return try {
            val response = registrationApi.registerForEvent(eventId)

           if (response.isSuccessful)
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Empty registration response")) else {
                Result.failure(
                    Exception(response.errorBody()?.string() ?: response.message())
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun cancelRegistration(eventId: Long): Result<Unit> {
        return try {
            val response = registrationApi.cancelRegistration(eventId)

            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(
                    Exception(response.errorBody()?.string() ?: response.message())
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
