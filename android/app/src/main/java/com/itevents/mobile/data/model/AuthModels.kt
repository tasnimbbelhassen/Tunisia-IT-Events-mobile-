
package com.itevents.mobile.data.model

/**
 * Data sent to the backend when a user creates an account.
 * Matches the Spring Boot RegisterRequest DTO.
 */
data class RegisterRequest(
    val fullName: String,
    val email: String,
    val password: String
)

/**
 * Data sent to the backend when a user logs in.
 * Matches the Spring Boot LoginRequest DTO.
 */
data class LoginRequest(
    val email: String,
    val password: String
)

/**
 * Authentication response returned by the backend.
 * Contains the JWT token and the authenticated user's information.
 */
data class AuthResponse(
    val token: String,
    val id: Long,
    val fullName: String,
    val email: String,
    val role: String
)
