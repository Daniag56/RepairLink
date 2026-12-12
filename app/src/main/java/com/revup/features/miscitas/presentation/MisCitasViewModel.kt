package com.revup.features.miscitas.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.revup.features.miscitas.data.repository.CitasRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MisCitasViewModel @Inject constructor(
    private val repository: CitasRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<MisCitasUiState>(
        MisCitasUiState.Initial
    )

    val uiState = _uiState.asStateFlow()

    fun cargarCitas() {
        viewModelScope.launch {
            _uiState.value = MisCitasUiState.Loading
            try {
                val citas = repository.readAllCitas().map { it.toUi() }

                _uiState.value = MisCitasUiState.Success(
                    proximas = citas.filter { it.estado != "Completada" },
                    pasadas = citas.filter { it.estado == "Completada" }
                )
            } catch (e: Exception) {
                _uiState.value = MisCitasUiState.Error("No se han podido cargar las citas")
            }
        }
    }

    init {
        cargarCitas()
    }
}

sealed class MisCitasUiState {

    object Initial : MisCitasUiState()

    object Loading : MisCitasUiState()

    data class Success(
        val proximas: List<CitaUi>,
        val pasadas: List<CitaUi>
    ) : MisCitasUiState()

    data class Error(
        val message: String
    ) : MisCitasUiState()
}
