
package com.itevents.mobile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itevents.mobile.data.model.EventRequest
import com.itevents.mobile.data.model.EventResponse
import com.itevents.mobile.data.repository.EventRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EventUiState(
    val events: List<EventResponse> = emptyList(),
    val selectedEvent: EventResponse? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val message: String? = null
)

class EventViewModel : ViewModel() {

    private val repository = EventRepository()

    private val _uiState = MutableStateFlow(EventUiState())
    val uiState: StateFlow<EventUiState> = _uiState.asStateFlow()

    // Load all events
    fun loadEvents() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val result = repository.getEvents()

            result.onSuccess { events ->
                _uiState.value = _uiState.value.copy(
                    events = events,
                    isLoading = false
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Unable to load events"
                )
            }
        }
    }

    // Search events by title
    fun searchEvents(title: String) {
        if (title.isBlank()) {
            loadEvents()
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val result = repository.searchEvents(title)

            result.onSuccess { events ->
                _uiState.value = _uiState.value.copy(
                    events = events,
                    isLoading = false
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Search failed"
                )
            }
        }
    }

    // Filter events by city
    fun filterByCity(city: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val result = repository.filterByCity(city)

            result.onSuccess { events ->
                _uiState.value = _uiState.value.copy(
                    events = events,
                    isLoading = false
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "City filter failed"
                )
            }
        }
    }

    // Filter events by type
    fun filterByType(type: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val result = repository.filterByType(type)

            result.onSuccess { events ->
                _uiState.value = _uiState.value.copy(
                    events = events,
                    isLoading = false
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Type filter failed"
                )
            }
        }
    }

    // Load event details
    fun loadEventDetails(eventId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val result = repository.getEventById(eventId)

            result.onSuccess { event ->
                _uiState.value = _uiState.value.copy(
                    selectedEvent = event,
                    isLoading = false
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Unable to load event details"
                )
            }
        }
    }

    // Create an event (ADMIN)
    fun createEvent(request: EventRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                message = null
            )

            val result = repository.createEvent(request)

            result.onSuccess {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = "Event created successfully"
                )
                loadEvents()
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Unable to create event"
                )
            }
        }
    }

    // Update an event (ADMIN)
    fun updateEvent(eventId: Long, request: EventRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                message = null
            )

            val result = repository.updateEvent(eventId, request)

            result.onSuccess { updatedEvent ->
                _uiState.value = _uiState.value.copy(
                    selectedEvent = updatedEvent,
                    isLoading = false,
                    message = "Event updated successfully"
                )
                loadEvents()
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Unable to update event"
                )
            }
        }
    }

    // Delete an event (ADMIN)
    fun deleteEvent(eventId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                message = null
            )

            val result = repository.deleteEvent(eventId)

            result.onSuccess {
                _uiState.value = _uiState.value.copy(
                    events = _uiState.value.events.filterNot {
                        it.id == eventId
                    },
                    selectedEvent = null,
                    isLoading = false,
                    message = "Event deleted successfully"
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Unable to delete event"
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
