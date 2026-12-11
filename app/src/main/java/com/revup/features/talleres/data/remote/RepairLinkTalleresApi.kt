package com.revup.features.talleres.data.remote

import com.revup.features.talleres.data.Taller
import retrofit2.Response
import retrofit2.http.GET

interface RepairLinkTalleresApi {
    @GET("api/talleres")
    suspend fun readAllTalleres(): Response<List<TallerResult>>
}

data class TallerResult(
    val id: Int,
    val cif: String,
    val nombreTaller: String,
    val tipoTaller: String,
    val direccionTaller: String,
    val puntosTaller: Double,
    val horarioTaller: String
)

fun TallerResult.toModel(): Taller = Taller(
    id = this.id,
    nombre = this.nombreTaller,
    tipo = this.tipoTaller,
    direccion = this.direccionTaller,
    puntos = this.puntosTaller,
    horario = this.horarioTaller
)