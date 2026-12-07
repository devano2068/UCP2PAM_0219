package com.example.ternakku.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.TernakApp
import com.example.ternakku.data.Resource
import com.example.ternakku.data.repository.AuthRepository
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as TernakApp
    private val repository = AuthRepository(app.api, app.tokenManager)

    var uiState by mutableStateOf(AuthUiState())
        private set

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            uiState = AuthUiState(error = "Email dan password wajib diisi")
            return
        }
        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)
            when (val result = repository.login(email.trim().lowercase(), password)) {
                is Resource.Success -> {
                    uiState = AuthUiState()
                    onSuccess()
                }
                is Resource.Error -> uiState = AuthUiState(error = result.message)
            }
        }
    }

    fun register(username: String, email: String, password: String, onSuccess: () -> Unit) {
        val error = when {
            username.trim().length < 3 -> "Username minimal 3 karakter"
            username.any { it.isWhitespace() } -> "Username tidak boleh mengandung spasi"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Format email salah"
            password.length < 8 -> "Password minimal 8 karakter"
            else -> null
        }
        if (error != null) {
            uiState = AuthUiState(error = error)
            return
        }
        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)
            when (val result = repository.register(username.trim(), email.trim().lowercase(), password)) {
                is Resource.Success -> {
                    uiState = AuthUiState()
                    onSuccess()
                }
                is Resource.Error -> uiState = AuthUiState(error = result.message)
            }
        }
    }

    fun clearError() {
        uiState = uiState.copy(error = null)
    }
}