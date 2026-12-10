package com.example.loggin.viewmodels

data class RecuperarContrasenaUiState(
    val email: String = "",
    val emailError: Int? = null,
    val isLoading: Boolean = false,
    val isEnviarEnabled: Boolean = false
)
