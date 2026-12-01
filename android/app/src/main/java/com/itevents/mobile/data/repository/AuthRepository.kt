
package com.itevents.mobile.data.repository

import com.itevents.mobile.data.api.RetrofitClient
import com.itevents.mobile.data.model.AuthResponse
import com.itevents.mobile.data.model.LoginRequest
import com.itevents.mobile.data.model.RegisterRequest

class AuthRepository {

    private val authApi = RetrofitClient.authApi

    suspend fun register(
        fullName: String,
        email: String,
        password: String
    ): Result<AuthResponse> {
        return try {
            val response = authApi.register(
                RegisterRequest(fullName, email, password)
            )

            if (response.isSuccessful) {
                val authResponse = response.body()

                if (authResponse != null) {
                    RetrofitClient.setAuthToken(authResponse.token)
                    Result.success(authResponse)
                } else {
                    Result.failure(Exception("Empty server response"))
                }
            } else {
                val error = response.errorBody()?.string()
                    ?: "Registration failed"
                Result.failure(Exception(error))
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    suspend fun login(
        email: String,
        password: String
    ): Result<AuthResponse> {
        return try {
            val response = authApi.login(
                LoginRequest(email, password)
            )

            if (response.isSuccessful) {
                val authResponse = response.body()

                if (authResponse != null) {
                    RetrofitClient.setAuthToken(authResponse.token)
                    Result.success(authResponse)
                } else {
                    Result.failure(Exception("Empty server response"))
                }
            } else {
                val error = response.errorBody()?.string()
                    ?: "Login failed"
                Result.failure(Exception(error))
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    fun logout() {
        RetrofitClient.clearAuthToken()
    }
}
