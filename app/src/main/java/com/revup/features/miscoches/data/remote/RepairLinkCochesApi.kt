package com.revup.features.miscoches.data.remote

import com.revup.features.miscoches.data.local.CocheEntity
import retrofit2.Response
import retrofit2.http.GET

interface RepairLinkCochesApi {
    @GET("api/coches")
    suspend fun readAllCoches(): Response<List<CocheResult>>
}

data class CocheResult(
    val id: Int,
    val marca: String,
    val modelo: String,
    val matricula: String,
    val numeroBastidor: String,
    val citas: List<CitaCocheResult>?
)

data class CitaCocheResult(
    val taller: TallerCocheResult,
    val servicio: ServicioResult
)

data class TallerCocheResult(
    val nombreTaller: String
)

data class ServicioResult(
    val estado: String,
    val historial: List<HistorialResult>
)

data class HistorialResult(
    val descripcion: String
)

fun CocheResult.toEntity(): CocheEntity {
    val cita = citas?.firstOrNull()
    val estado = cita?.servicio?.estado ?: ""
    val pasoActual = when (estado) {
        "PENDIENTE" -> 1
        "EN_REVISION" -> 2
        "EN_REPARACION", "ESPERANDO_REPUESTOS" -> 3
        "COMPLETADO" -> 4
        else -> 0
    }

    return CocheEntity(
        id = id,
        marca = marca,
        modelo = modelo,
        matricula = matricula,
        numeroBastidor = numeroBastidor,
        taller = cita?.taller?.nombreTaller ?: "",
        estado = estado,
        paso = cita?.servicio?.historial?.firstOrNull()?.descripcion ?: "",
        pasoActual = pasoActual,
        pasosTotales = if (estado.isEmpty()) 0 else 4
    )
}
