
package com.itevents.mobile.data.model

/**
 * Represents an event received from the Spring Boot API.
 */
data class EventResponse(
    val id: Long,
    val title: String,
    val description: String,
    val city: String,
    val location: String,
    val eventDate: String,
    val type: String,
    val price: Double,
    val imageUrl: String?
)

/**
 * Data sent to the backend when an administrator creates or updates an event.
 */
data class EventRequest(
    val title: String,
    val description: String,
    val city: String,
    val location: String,
    val eventDate: String,
    val type: String,
    val price: Double,
    val imageUrl: String?
)
