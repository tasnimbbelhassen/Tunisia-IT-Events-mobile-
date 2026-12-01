
package com.itevents.mobile.data.api

import com.itevents.mobile.data.model.RegistrationResponse
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface RegistrationApi {

    // Get registrations of the connected user
    @GET("api/registrations/me")
    suspend fun getMyRegistrations():
            Response<List<RegistrationResponse>>

    // Register the connected user for an event
    @POST("api/registrations/{eventId}")
    suspend fun registerForEvent(
        @Path("eventId") eventId: Long
    ): Response<RegistrationResponse>

    // Cancel an event registration
    @DELETE("api/registrations/{eventId}")
    suspend fun cancelRegistration(
        @Path("eventId") eventId: Long
    ): Response<Unit>
}
