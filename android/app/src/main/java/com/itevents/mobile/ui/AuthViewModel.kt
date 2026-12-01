
package com.itevents.mobile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itevents.mobile.data.model.AuthResponse
import com.itevents.mobile.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val user: AuthResponse? = null,
    val error: String? = null,
    val isAuthenticated: Boolean = false
)

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun register(
        fullName: String,
        email: String,
        password: String
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val result = repository.register(fullName, email, password)

            result.onSuccess { response ->
                _uiState.value = AuthUiState(
                    user = response,
                    isAuthenticated = true
                )
            }

            result.onFailure { exception ->
                _uiState.value = AuthUiState(
                    error = exception.message ?: "Registration failed"
                )
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val result = repository.login(email, password)

            result.onSuccess { response ->
                _uiState.value = AuthUiState(
                    user = response,
                    isAuthenticated = true
                )
            }

            result.onFailure { exception ->
                _uiState.value = AuthUiState(
                    error = exception.message ?: "Login failed"
                )
            }
        }
    }

    fun logout() {
        repository.logout()
        _uiState.value = AuthUiState()
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
