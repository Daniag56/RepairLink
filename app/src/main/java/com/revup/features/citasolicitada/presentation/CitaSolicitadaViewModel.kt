package com.revup.features.citasolicitada.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.revup.core.navigation.Routes
import com.revup.features.miscitas.data.repository.CitasRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class CitaSolicitadaViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: CitasRepository
) : ViewModel() {

    private val ruta = savedStateHandle.toRoute<Routes.CitaSolicitada>()

    private val nombresDias = listOf(
        "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    )

    private val nombresMeses = listOf(
        "enero", "febrero", "marzo", "abril", "mayo", "junio",
        "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"
    )

    private val _taller = MutableStateFlow("")
    val taller = _taller.asStateFlow()

    private val _dia = MutableStateFlow("")
    val dia = _dia.asStateFlow()

    private val _hora = MutableStateFlow("")
    val hora = _hora.asStateFlow()

    private val _vehiculo = MutableStateFlow("")
    val vehiculo = _vehiculo.asStateFlow()

    private val _motivo = MutableStateFlow("")
    val motivo = _motivo.asStateFlow()

    init {
        cargarCita()
    }

    private fun cargarCita() {
        viewModelScope.launch {
            val cita = repository.readCita(ruta.citaId)
            if (cita != null) {
                val fecha = LocalDate.parse(cita.fecha)
                _taller.value = cita.taller
                _dia.value = "${nombresDias[fecha.dayOfWeek.value - 1]} ${fecha.dayOfMonth} de ${nombresMeses[fecha.monthValue - 1]}"
                _hora.value = cita.hora
                _vehiculo.value = cita.coche
                _motivo.value = cita.motivo
            }
        }
    }
}
