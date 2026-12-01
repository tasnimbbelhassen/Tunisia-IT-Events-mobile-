
package com.itevents.mobile.data.api

import com.itevents.mobile.data.model.EventRequest
import com.itevents.mobile.data.model.EventResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface EventApi {

    // Get all events
    @GET("api/events")
    suspend fun getEvents(): Response<List<EventResponse>>

    // Get one event by its ID
    @GET("api/events/{id}")
    suspend fun getEventById(
        @Path("id") eventId: Long
    ): Response<EventResponse>

    // Search events by title
    @GET("api/events")
    suspend fun searchEvents(
        @Query("title") title: String
    ): Response<List<EventResponse>>

    // Filter events by city
    @GET("api/events")
    suspend fun filterByCity(
        @Query("city") city: String
    ): Response<List<EventResponse>>

    // Filter events by type
    @GET("api/events")
    suspend fun filterByType(
        @Query("type") type: String
    ): Response<List<EventResponse>>

    // Filter events by city and type together
    @GET("api/events")
    suspend fun filterByCityAndType(
        @Query("city") city: String,
        @Query("type") type: String
    ): Response<List<EventResponse>>

    // Create an event (ADMIN only)
    @POST("api/events")
    suspend fun createEvent(
        @Body request: EventRequest
    ): Response<EventResponse>

    // Update an event (ADMIN only)
    @PUT("api/events/{id}")
    suspend fun updateEvent(
        @Path("id") eventId: Long,
        @Body request: EventRequest
    ): Response<EventResponse>

    // Delete an event (ADMIN only)
    @DELETE("api/events/{id}")
    suspend fun deleteEvent(
        @Path("id") eventId: Long
    ): Response<Unit>
}
