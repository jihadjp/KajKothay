package com.jihadjpbd.mykmp.shared.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jihadjpbd.mykmp.shared.data.models.ApiUserDto
import com.jihadjpbd.mykmp.shared.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface AuthUiState {
    data object Idle : AuthUiState
    data object Loading : AuthUiState
    data class Success(val user: ApiUserDto) : AuthUiState
    data class OtpSent(val phone: String, val devCode: String?) : AuthUiState
    data class Error(val message: String) : AuthUiState
}

class AuthViewModel(
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(phone: String, pass: String) {
        if (phone.isBlank() || pass.isBlank()) {
            _uiState.value = AuthUiState.Error("Phone and password cannot be empty")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            val result = authRepository.login(phone, pass)
            result.onSuccess { user ->
                _uiState.value = AuthUiState.Success(user)
            }.onFailure { ex ->
                _uiState.value = AuthUiState.Error(ex.message ?: "Login failed")
            }
        }
    }

    fun requestOtp(phone: String) {
        if (phone.isBlank()) {
            _uiState.value = AuthUiState.Error("Phone number cannot be empty")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            val result = authRepository.requestOtp(phone)
            result.onSuccess { res ->
                _uiState.value = AuthUiState.OtpSent(res.phone, res.devCode)
            }.onFailure { ex ->
                _uiState.value = AuthUiState.Error(ex.message ?: "Failed to request OTP")
            }
        }
    }

    fun verifyOtp(phone: String, code: String) {
        if (code.isBlank()) {
            _uiState.value = AuthUiState.Error("OTP code cannot be empty")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            val result = authRepository.verifyOtp(phone, code)
            result.onSuccess {
                // Fetch user if logged in
                val user = authRepository.getSavedUser()
                if (user != null) {
                    _uiState.value = AuthUiState.Success(user)
                } else {
                    _uiState.value = AuthUiState.Idle
                }
            }.onFailure { ex ->
                _uiState.value = AuthUiState.Error(ex.message ?: "OTP verification failed")
            }
        }
    }

    fun logout() {
        authRepository.logout()
        _uiState.value = AuthUiState.Idle
    }

    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }
}
