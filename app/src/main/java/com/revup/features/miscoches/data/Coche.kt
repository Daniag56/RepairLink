package com.revup.features.miscoches.data

data class Coche(
    val id: Int,
    val marca: String,
    val modelo: String,
    val matricula: String,
    val numeroBastidor: String,
    val taller: String,
    val estado: String,
    val paso: String,
    val pasoActual: Int,
    val pasosTotales: Int
)
