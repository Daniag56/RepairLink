package com.revup.features.miscoches.data.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.revup.features.miscoches.data.Coche

@Entity(tableName = "coche")
data class CocheEntity(
    @PrimaryKey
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

fun CocheEntity.toModel(): Coche {
    return Coche(
        id = id,
        marca = marca,
        modelo = modelo,
        matricula = matricula,
        numeroBastidor = numeroBastidor,
        taller = taller,
        estado = estado,
        paso = paso,
        pasoActual = pasoActual,
        pasosTotales = pasosTotales
    )
}
