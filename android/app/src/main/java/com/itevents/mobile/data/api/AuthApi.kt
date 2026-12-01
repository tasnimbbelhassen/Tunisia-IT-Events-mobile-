
package com.itevents.mobile.data.api

import com.itevents.mobile.data.model.AuthResponse
import com.itevents.mobile.data.model.LoginRequest
import com.itevents.mobile.data.model.RegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * Defines authentication requests sent to the Spring Boot backend.
 */
interface AuthApi {

    @POST("api/auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<AuthResponse>

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>
}
