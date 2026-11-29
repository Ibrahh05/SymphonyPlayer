package com.example.loggin.viewmodels

sealed interface RecuperarContrasenaUiEvent {
    object NavigateBackToLogin : RecuperarContrasenaUiEvent
    data class ShowError(val messageResId: Int) : RecuperarContrasenaUiEvent
}
