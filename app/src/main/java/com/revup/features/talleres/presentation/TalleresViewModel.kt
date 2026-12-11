package com.revup.features.talleres.presentation


import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import com.revup.features.talleres.data.repository.TalleresRepository
import kotlinx.coroutines.launch



@HiltViewModel
class TalleresViewModel @Inject constructor(
    private val repository: TalleresRepository
) : ViewModel() {

    //Variable que guarda el estado de la pantalla (para usar el StateFlow)
    private val _uiState = MutableStateFlow<TalleresUiState>(value = TalleresUiState.Initial)

    // Variable pública para que la pantalla observe el estado
    val uiState = _uiState.asStateFlow()

    fun cargarTalleres() {
        viewModelScope.launch {
            _uiState.value  = TalleresUiState.Loading
            try {
                val talleres = repository.readAllTalleres()

                if (talleres.isEmpty()){
                    _uiState.value = TalleresUiState.Empty
                }else{
                    _uiState.value = TalleresUiState.Success(
                        talleres = talleres.map { it.toUi() }
                    )
                }
            }catch (e : Exception){
                _uiState.value = TalleresUiState.Error("No se han podido cargar los talleres")
            }
        }
    }

    init {
        cargarTalleres()
    }
}
    sealed class TalleresUiState {
        object Initial: TalleresUiState()
        object Loading : TalleresUiState()
        object Empty : TalleresUiState()

        data class Error(val message: String): TalleresUiState()
        data class Success(val talleres: List<TallerUi>): TalleresUiState()
    }