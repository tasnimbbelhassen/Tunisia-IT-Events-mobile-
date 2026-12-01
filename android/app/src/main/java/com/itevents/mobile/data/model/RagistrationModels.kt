
package com.itevents.mobile.data.model

/**
 * Represents a user's registration for an event.
 * Matches the Spring Boot RegistrationResponse DTO.
 */
data class RegistrationResponse(
    val id: Long,
    val eventId: Long,
    val eventTitle: String,
    val city: String,
    val eventDate: String,
    val registeredAt: String
)
