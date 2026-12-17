package com.revup.features.auth.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RepairLinkCitasApi {
    @POST("api/citas")
    suspend fun createCita(@Body citaBody: RepairLinkCitaBody): Response<CitaResult>
}

data class RepairLinkCitaBody(
    val tallerId: Int,
    val cocheId: Int,
    val fecha: String,
    val hora: String,
    val motivo: String,
    val descripcion: String,
)

data class CitaResult(
    val tallerId: Int,
    val cocheId: Int,
    val fecha: String,
    val hora: String,
    val motivo: String,
    val descripcion: String?,
    val estado: String,
)