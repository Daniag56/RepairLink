package com.revup.features.miscitas.data.remote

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
    val tallerId: Int,
    val cocheId: Int,
    val fecha: String,
    val hora: String,
    val motivo: String,
    val descripcion: String?,
    val estado: String,
)