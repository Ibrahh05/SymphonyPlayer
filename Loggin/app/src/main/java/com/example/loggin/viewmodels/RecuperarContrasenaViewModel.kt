package com.example.loggin.viewmodels

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loggin.R
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RecuperarContrasenaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RecuperarContrasenaUiState())
    val uiState: StateFlow<RecuperarContrasenaUiState> = _uiState.asStateFlow()

    private val _uiEvent = Channel<RecuperarContrasenaUiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onEmailChanged(email: String) {
        _uiState.update { state ->
            val emailError = validateEmail(email)
            state.copy(
                email = email,
                emailError = emailError,
                isEnviarEnabled = email.isNotBlank() && emailError == null
            )
        }
    }

    fun onEnviarClicked() {
        val state = _uiState.value
        if (!state.isEnviarEnabled || state.isLoading) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            delay(1200)
            _uiState.update { it.copy(isLoading = false) }

            if (Patterns.EMAIL_ADDRESS.matcher(state.email).matches()) {
                _uiEvent.send(RecuperarContrasenaUiEvent.NavigateBackToLogin)
            } else {
                _uiEvent.send(RecuperarContrasenaUiEvent.ShowError(R.string.invalid_email_err))
            }
        }
    }

    private fun validateEmail(email: String): Int? {
        return when {
            email.isEmpty() -> null
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> R.string.invalid_email_err
            else -> null
        }
    }
}
