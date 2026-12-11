package com.revup.features.talleres.data

data class Taller(
    val id: Int,
    val nombre: String,
    val tipo: String,
    val direccion: String,
    val puntos: Double,
    val horario: String
)
