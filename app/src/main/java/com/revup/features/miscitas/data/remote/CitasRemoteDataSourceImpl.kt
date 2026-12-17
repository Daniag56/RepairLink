package com.revup.features.miscitas.data.remote

import com.revup.core.remote.RepairLinkApi
import com.revup.features.auth.data.remote.RepairLinkCitaBody
import javax.inject.Inject

class CitasRemoteDataSourceImpl @Inject constructor(
    private val _api: RepairLinkApi
): CitasRemoteDataSource {
    override suspend fun createCita(
        tallerId: Int,
        cocheId: Int,
        fecha: String,
        hora: String,
        motivo: String,
        descripcion: String
    ): Boolean {
        val response = _api.createCita(citaBody = RepairLinkCitaBody(
            tallerId = tallerId,
            cocheId = cocheId,
            fecha = fecha,
            hora = hora,
            motivo = motivo,
            descripcion = descripcion
        ))
        return response.isSuccessful
    }
}