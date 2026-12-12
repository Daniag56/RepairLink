package com.revup.features.miscitas.presentation

import com.revup.features.miscitas.data.Cita
import java.time.DayOfWeek
import java.time.LocalDate

data class CitaUi(
    val id: Int,
    val dia: String,
    val numero: String,
    val hora: String,
    val taller: String,
    val motivo: String,
    val coche: String,
    val estado: String,
    val accion: String
)

fun Cita.toUi(): CitaUi {
    val fechaCita = LocalDate.parse(fecha)

    val dia = when (fechaCita.dayOfWeek) {
        DayOfWeek.MONDAY -> "LUN"
        DayOfWeek.TUESDAY -> "MAR"
        DayOfWeek.WEDNESDAY -> "MIÉ"
        DayOfWeek.THURSDAY -> "JUE"
        DayOfWeek.FRIDAY -> "VIE"
        DayOfWeek.SATURDAY -> "SÁB"
        else -> "DOM"
    }

    val accion = when (estado) {
        "Completada" -> "Valorar"
        "Confirmada" -> "Cómo llegar"
        else -> "Cancelar"
    }

    return CitaUi(
        id = id,
        dia = dia,
        numero = fechaCita.dayOfMonth.toString(),
        hora = hora,
        taller = taller,
        motivo = motivo,
        coche = coche,
        estado = estado,
        accion = accion
    )
}
