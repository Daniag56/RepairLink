package com.revup.features.elegirdia.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.revup.core.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class ElegirDiaViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val ruta = savedStateHandle.toRoute<Routes.ElegirDia>()
    val nombre = ruta.nombre

    private val nombresMeses = listOf(
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    )

    private val hoy = LocalDate.now()
    private var mesActual = hoy.withDayOfMonth(1)
    private val _diaElegido = MutableStateFlow<LocalDate?>(null)
    val diaElegido = _diaElegido.asStateFlow()

    private val _textoMes = MutableStateFlow("")
    val textoMes = _textoMes.asStateFlow()

    private val _textoDia = MutableStateFlow("Elige un día")
    val textoDia = _textoDia.asStateFlow()

    private val _semanas = MutableStateFlow<List<List<DiaUi>>>(emptyList())
    val semanas = _semanas.asStateFlow()

    init {
        actualizarCalendario()
    }

    fun onElegirDia(numero: Int){
        val fecha = mesActual.withDayOfMonth(numero)
        _diaElegido.value = fecha
        _textoDia.value = "Día ${fecha.dayOfMonth} de ${nombresMeses[fecha.monthValue - 1]}"
        actualizarCalendario()
    }

    fun onMesSiguiente(){
        mesActual = mesActual.plusMonths(1)
        actualizarCalendario()
    }

    fun onMesAnterior(){
        if(mesActual.isAfter(hoy.withDayOfMonth(1))){
            mesActual = mesActual.minusMonths(1)
            actualizarCalendario()
        }
    }

    private fun actualizarCalendario(){
        _textoMes.value = "${nombresMeses[mesActual.monthValue - 1]} ${mesActual.year}"

        val dias = mutableListOf<DiaUi>()

        for(i in 1 until mesActual.dayOfWeek.value){
            dias.add(DiaUi(0, "Vacío"))
        }

        for (numero in 1..mesActual.lengthOfMonth()){
            val fecha = mesActual.withDayOfMonth(numero)
            val estado = if (fecha == _diaElegido.value){
                "Seleccionado"
            }else if(fecha.isBefore(hoy) || fecha.dayOfWeek.value == 7){
                "No disponible"
            }else if(fecha == hoy){
                "Hoy"
            }else{
                "Libre"
            }
            dias.add(DiaUi(numero,estado))
        }

        val semanas = mutableListOf<List<DiaUi>>()
        var semana = mutableListOf<DiaUi>()

        for (dia in dias){
            semana.add(dia)
            if (semana.size == 7){
                semanas.add(semana)
                semana = mutableListOf()
            }
        }

        if (semana.isNotEmpty()){
            while (semana.size < 7){
                semana.add(DiaUi(0,"Vacío"))
            }
            semanas.add(semana)
        }
        _semanas.value = semanas
    }
}
