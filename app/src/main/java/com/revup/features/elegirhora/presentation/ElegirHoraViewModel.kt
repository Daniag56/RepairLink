package com.revup.features.elegirhora.presentation

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.revup.core.navigation.Routes
import com.revup.features.miscitas.data.remote.NuevaCitaDto
import com.revup.features.miscitas.data.repository.CitasRepository
import com.revup.features.miscoches.data.Coche
import com.revup.features.miscoches.data.repository.CochesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class ElegirHoraViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val citasRepository: CitasRepository,
    private val cochesRepository: CochesRepository
) : ViewModel() {

    private val ruta = savedStateHandle.toRoute<Routes.ElegirHora>()
    val nombre = ruta.nombre

    private val nombresMeses = listOf(
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    )

    private val fecha = LocalDate.parse(ruta.fecha)
    val textoFecha = "${fecha.dayOfMonth} de ${nombresMeses[fecha.monthValue - 1]}"

    val filasHoras = listOf(
        listOf(
            HoraUi("09:00", true),
            HoraUi("09:30", false),
            HoraUi("10:00", true)
        ),
        listOf(
            HoraUi("10:30", true),
            HoraUi("11:00", false),
            HoraUi("11:30", true)
        ),
        listOf(
            HoraUi("12:00", false),
            HoraUi("16:00", false),
            HoraUi("16:30", true)
        ),
        listOf(
            HoraUi("17:00", false),
            HoraUi("17:30", true),
            HoraUi("18:00", false)
        )
    )

    val filasMotivos = listOf(
        listOf("Revisión", "Frenos", "Aceite"),
        listOf("Neumáticos", "Otro")
    )

    private val _horaElegida = MutableStateFlow("10:30")
    val horaElegida = _horaElegida.asStateFlow()

    private val _motivoElegido = MutableStateFlow("Revisión")
    val motivoElegido = _motivoElegido.asStateFlow()

    private val _coches = MutableStateFlow<List<Coche>>(emptyList())
    val coches = _coches.asStateFlow()

    private val _cocheElegido = MutableStateFlow<Coche?>(null)
    val cocheElegido = _cocheElegido.asStateFlow()

    val comentarioTextFieldState = TextFieldState()

    private val _state = MutableStateFlow<ElegirHoraState>(ElegirHoraState.Initial)
    val state = _state.asStateFlow()

    init {
        cargarCoches()
    }

    private fun cargarCoches() {
        viewModelScope.launch {
            try {
                val lista = cochesRepository.readAllCoches()
                _coches.value = lista
                if (lista.isNotEmpty()) {
                    _cocheElegido.value = lista[0]
                }
            } catch (e: Exception) {
                _state.value = ElegirHoraState.Error("No se han podido cargar tus coches")
            }
        }
    }

    fun onElegirHora(hora: String) {
        _horaElegida.value = hora
    }

    fun onElegirMotivo(motivo: String) {
        _motivoElegido.value = motivo
    }

    fun onElegirCoche(coche: Coche) {
        _cocheElegido.value = coche
    }

    fun onSolicitarCita() {
        val coche = _cocheElegido.value
        if (coche == null) {
            _state.value = ElegirHoraState.Error("Elige un coche para la cita")
        }else {

            val comentario = comentarioTextFieldState.text.toString()
            val descripcion = if (comentario.isBlank()) _motivoElegido.value else comentario

            _state.value = ElegirHoraState.Creating
            viewModelScope.launch {
                try {
                    val citaId = citasRepository.crearCita(
                        NuevaCitaDto(
                            tallerId = ruta.tallerId,
                            cocheId = coche.id,
                            fecha = ruta.fecha,
                            hora = _horaElegida.value,
                            motivo = _motivoElegido.value,
                            descripcion = descripcion
                        ),
                        ruta.nombre
                    )
                    _state.value = ElegirHoraState.Created(citaId)
                } catch (e: IOException) {
                    _state.value = ElegirHoraState.Error("No se ha podido solicitar la cita")
                }
            }
        }
    }
}

sealed interface ElegirHoraState {
    data object Initial : ElegirHoraState
    data object Creating : ElegirHoraState
    data class Created(val citaId: Int) : ElegirHoraState
    data class Error(val mensaje: String) : ElegirHoraState
}
