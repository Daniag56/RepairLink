package com.revup.features.miscitas.data.remote

import com.revup.core.remote.RepairLinkApi
import java.io.IOException
import javax.inject.Inject

class CitasRemoteDataSourceImpl @Inject constructor(
    private val _api: RepairLinkApi
): CitasRemoteDataSource {

    override suspend fun crearCita(cita: NuevaCitaDto): CitaDto{
        val respuesta = _api.crearCita(cita)
        val citaCreada = respuesta.body()
        if (!respuesta.isSuccessful || citaCreada == null){
            throw IOException("La API a contestado ${respuesta.code()}")
        }
        return citaCreada
    }
}