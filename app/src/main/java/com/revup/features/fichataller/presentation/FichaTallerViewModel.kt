package com.revup.features.fichataller.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.revup.core.navigation.Routes
import com.revup.features.talleres.data.Taller
import com.revup.features.talleres.data.repository.TalleresRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class FichaTallerViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: TalleresRepository
) : ViewModel(){
    private val ruta = savedStateHandle.toRoute<Routes.FichaTaller>()

    private val _state = MutableStateFlow<FichaTallerState>(FichaTallerState.Loading)
    private val state = _state.asStateFlow()

    init {
        cargarTaller()
    }

    fun cargarTaller(){
        viewModelScope.launch {
            _state.value = FichaTallerState.Loading
            try {
                val taller = repository.readTaller(ruta.tallerId)
                if (taller == null){
                    _state.value = FichaTallerState.Error("No se ha encontrado el taller")
                }else{
                    _state.value = FichaTallerState.Success(taller)
                }
            }catch (e: IOException){
                _state.value = FichaTallerState.Error("No se ha podido cargar el taller")
            }
        }
    }

}

sealed interface FichaTallerState {
    data object Loading : FichaTallerState
    data class Success(val taller : Taller) : FichaTallerState
    data class Error(val mensaje: String): FichaTallerState
}
