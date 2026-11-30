package com.revup.features.perfil.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.revup.features.auth.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@HiltViewModel
class PerfilViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PerfilUiState>(
        PerfilUiState.Initial
    )
    val uiState = _uiState.asStateFlow()

    init {
        cargarPerfil()
    }

    fun cargarPerfil() {
        viewModelScope.launch {
            _uiState.value = PerfilUiState.Loading

            delay(1500)

            val nombre = repository.name.first()
            val correo = repository.email.first()

            if (nombre == null || correo == null) {
                _uiState.value = PerfilUiState.Error(
                    "No se han encontrado los datos de la sesion, vuelve a intentarlo"
                )
            } else {
                _uiState.value = PerfilUiState.Success(
                    nombre = nombre,
                    correo = correo,
                    iniciales = obtenerIniciales(nombre),
                    notificaciones = 0
                )
            }
        }
    }


    fun cerrarSesion() {
        viewModelScope.launch {
            repository.logout()
        }
    }

    private fun obtenerIniciales(nombre: String): String {
        return nombre.split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
    }
}
sealed class PerfilUiState {

    object Initial : PerfilUiState()

    object Loading : PerfilUiState()

    object Empty : PerfilUiState()

    data class Success(
        val nombre: String,
        val correo: String,
        val iniciales: String,
        val notificaciones: Int
    ) : PerfilUiState()

    data class Error(
        val message: String
    ) : PerfilUiState()
}