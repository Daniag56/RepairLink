package com.revup.features.talleres.presentation

import com.revup.features.talleres.data.Taller

data class TallerUi(
    val id: Int,
    val nombre: String,
    val destacado: Boolean,
    val valoracion: Double,
    val numeroResenas: Int,
    val distancia: String,
    val direccion: String,
    val servicios: List<String>,
    val disponibilidad: String
)

fun Taller.toUi(): TallerUi = TallerUi(
    id = this.id,
    nombre = this.nombre,
    destacado = false,
    valoracion = this.puntos,
    numeroResenas = 0,
    distancia = "",
    direccion = this.direccion,
    servicios = listOf(this.tipo),
    disponibilidad = this.horario
)
