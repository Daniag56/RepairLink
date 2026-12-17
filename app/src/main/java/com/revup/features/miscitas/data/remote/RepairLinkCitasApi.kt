package com.revup.features.miscitas.data.remote

import androidx.compose.runtime.snapshots.SnapshotId
import com.revup.features.miscitas.data.local.CitaEntity
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RepairLinkCitasApi {
    @POST("api/citas")
    suspend fun crearCita(@Body citaBody: NuevaCitaDto): Response<CitaDto>
}

data class NuevaCitaDto(
    val tallerId: Int,
    val cocheId: Int,
    val fecha: String,
    val hora: String,
    val motivo: String,
    val descripcion: String,
)

data class CitaDto(
    val id:  Int,
    val cocheId: Int,
    val fecha: String,
    val hora: String,
    val motivo: String,
    val descripcion: String?,
    val estado: String,
)

fun CitaDto.toEntity(taller: String): CitaEntity {
    val estadoCita = when (estado) {
        "PENDIENTE" -> "Pendiente de confirmar"
        "CONFIRMADA" -> "Confirmada"
        "RECHAZADA" -> "Rechazada"
        "CANCELADA" -> "Cancelada"
        "COMPLETADA" -> "Completada"
        else -> estado
    }
    return CitaEntity(
        id = id,
        cocheId = cocheId,
        taller = taller,
        fecha = fecha,
        hora = hora,
        motivo = motivo,
        estado = estadoCita
    )
}