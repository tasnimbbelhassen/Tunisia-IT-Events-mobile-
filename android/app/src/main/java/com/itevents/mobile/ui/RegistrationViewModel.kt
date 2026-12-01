
package com.itevents.mobile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itevents.mobile.data.model.RegistrationResponse
import com.itevents.mobile.data.repository.RegistrationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class RegistrationUiState(
    val registrations: List<RegistrationResponse> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val message: String? = null
)

class RegistrationViewModel : ViewModel() {

    private val repository = RegistrationRepository()

    private val _uiState = MutableStateFlow(RegistrationUiState())
    val uiState: StateFlow<RegistrationUiState> = _uiState.asStateFlow()

    // Load the connected user's registrations
    fun loadMyRegistrations() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val result = repository.getMyRegistrations()

            result.onSuccess { registrations ->
                _uiState.value = _uiState.value.copy(
                    registrations = registrations,
                    isLoading = false
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Unable to load registrations"
                )
            }
        }
    }

    // Register for an event
    fun registerForEvent(eventId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                message = null
            )

            val result = repository.registerForEvent(eventId)

            result.onSuccess { registration ->
                _uiState.value = _uiState.value.copy(
                    registrations = _uiState.value.registrations
                        .filterNot { it.eventId == registration.eventId } +
                            registration,
                    isLoading = false,
                    message = "Registration successful"
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Registration failed"
                )
            }
        }
    }

    // Cancel an event registration
    fun cancelRegistration(eventId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                message = null
            )

            val result = repository.cancelRegistration(eventId)

            result.onSuccess {
                _uiState.value = _uiState.value.copy(
                    registrations = _uiState.value.registrations
                        .filterNot { it.eventId == eventId },
                    isLoading = false,
                    message = "Registration cancelled successfully"
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Cancellation failed"
                )
            }
        }
    }

    // Clear error and success messages
    fun clearMessages() {
        _uiState.value = _uiState.value.copy(
            error = null,
            message = null
        )
    }
}
