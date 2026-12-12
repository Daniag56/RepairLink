package com.revup.features.miscoches.presentation

import com.revup.features.miscoches.data.Coche

data class CocheUi(
    val id: Int,
    val nombre: String,
    val matricula: String,
    val taller: String,
    val estado: String,
    val paso: String,
    val pasoActual: Int,
    val pasosTotales: Int
)

fun Coche.toUi(): CocheUi {
    return CocheUi(
        id = id,
        nombre = "$marca $modelo",
        matricula = matricula,
        taller = taller,
        estado = estado,
        paso = paso,
        pasoActual = pasoActual,
        pasosTotales = pasosTotales
    )
}
