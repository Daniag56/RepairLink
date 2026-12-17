package com.revup.features.miscitas.data.remote

import com.revup.core.remote.RepairLinkApi
import java.io.IOException
import javax.inject.Inject

class CitasRemoteDataSourceImpl @Inject constructor(
    private val _api: RepairLinkApi
): CitasRemoteDataSource {

    override suspend fun crearCita(cita: NuevaCitaDto){
        val respuesta = _api.crearCita(cita)

        if (!respuesta.isSuccessful){
            throw IOException("La API a contestado ${respuesta.code()}")
        }
    }
}