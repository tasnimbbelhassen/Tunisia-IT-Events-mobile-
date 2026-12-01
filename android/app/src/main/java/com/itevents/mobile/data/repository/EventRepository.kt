
package com.itevents.mobile.data.repository

import com.itevents.mobile.data.api.RetrofitClient
import com.itevents.mobile.data.model.EventRequest
import com.itevents.mobile.data.model.EventResponse

/**
 * Handles event operations between the UI and backend.
 */
class EventRepository {

    private val eventApi = RetrofitClient.eventApi

    /**
     * Retrieve all events.
     */
    suspend fun getEvents(): Result<List<EventResponse>> {
        return try {
            val response = eventApi.getEvents()

            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(
                    Exception("Failed to load events: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    /**
     * Retrieve an event by its ID.
     */
    suspend fun getEventById(eventId: Long): Result<EventResponse> {
        return try {
            val response = eventApi.getEventById(eventId)

            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Event not found"))
            } else {
                Result.failure(
                    Exception("Failed to load event: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    /**
     * Search events by title.
     */
    suspend fun searchEvents(query: String): Result<List<EventResponse>> {
        return try {
            val response = eventApi.searchEvents(query)

            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(
                    Exception("Search failed: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    /**
     * Filter events by city.
     */
    suspend fun filterByCity(city: String): Result<List<EventResponse>> {
        return try {
            val response = eventApi.filterByCity(city)

            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(
                    Exception("City filter failed: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    /**
     * Filter events by type.
     */
    suspend fun filterByType(type: String): Result<List<EventResponse>> {
        return try {
            val response = eventApi.filterByType(type)

            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(
                    Exception("Type filter failed: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    /**
     * Create a new event (ADMIN only).
     */
    suspend fun createEvent(request: EventRequest): Result<EventResponse> {
        return try {
            val response = eventApi.createEvent(request)

            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Empty server response"))
            } else {
                Result.failure(
                    Exception("Event creation failed: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    /**
     * Update an existing event (ADMIN only).
     */
    suspend fun updateEvent(
        eventId: Long,
        request: EventRequest
    ): Result<EventResponse> {
        return try {
            val response = eventApi.updateEvent(eventId, request)

            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Empty server response"))
            } else {
                Result.failure(
                    Exception("Event update failed: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }

    /**
     * Delete an event (ADMIN only).
     */
    suspend fun deleteEvent(eventId: Long): Result<Unit> {
        return try {
            val response = eventApi.deleteEvent(eventId)

            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(
                    Exception("Event deletion failed: ${response.code()}")
                )
            }
        } catch (e: Exception) {
            Result.failure(
                Exception(e.message ?: "Unable to connect to the server")
            )
        }
    }
    suspend fun filterByCityAndType(
        city: String,
        type: String
    ): Result<List<EventResponse>> {
        return try {
            val response = RetrofitClient.eventApi
                .filterByCityAndType(city, type)

            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(
                    Exception(response.errorBody()?.string() ?: "Unable to filter events")
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
