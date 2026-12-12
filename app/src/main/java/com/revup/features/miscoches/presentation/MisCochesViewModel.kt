package com.revup.features.miscoches.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.revup.features.miscoches.data.repository.CochesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MisCochesViewModel @Inject constructor(
    private val repository: CochesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<MisCochesUiState>(
        MisCochesUiState.Initial
    )

    val uiState = _uiState.asStateFlow()

    fun cargarCoches() {
        viewModelScope.launch {
            _uiState.value = MisCochesUiState.Loading
            try {
                val coches = repository.readAllCoches()

                if (coches.isEmpty()) {
                    _uiState.value = MisCochesUiState.Empty
                } else {
                    _uiState.value = MisCochesUiState.Success(
                        coches = coches.map { it.toUi() }
                    )
                }
            } catch (e: Exception) {
                _uiState.value = MisCochesUiState.Error("No se han podido cargar los coches")
            }
        }
    }

    init {
        cargarCoches()
    }
}

sealed class MisCochesUiState {

    object Initial : MisCochesUiState()

    object Loading : MisCochesUiState()

    object Empty : MisCochesUiState()

    data class Success(
        val coches: List<CocheUi>
    ) : MisCochesUiState()

    data class Error(
        val message: String
    ) : MisCochesUiState()
}
