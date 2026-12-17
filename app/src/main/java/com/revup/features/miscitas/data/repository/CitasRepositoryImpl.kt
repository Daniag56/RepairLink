package com.revup.features.miscitas.data.repository

import com.revup.core.data.local.DatosDeEjemplo
import com.revup.features.miscitas.data.Cita
import com.revup.features.miscitas.data.local.CitaDao
import com.revup.features.miscitas.data.local.toModel
import com.revup.features.miscitas.data.remote.CitasRemoteDataSource
import javax.inject.Inject

class CitasRepositoryImpl @Inject constructor(
    private val citaDao: CitaDao,
    private val _remoteDataSource: CitasRemoteDataSource
) : CitasRepository {

    override suspend fun readAllCitas(): List<Cita> {
        return citaDao.getAll().map { it.toModel() }
    }

    override suspend fun createCita(
        tallerId: Int,
        cocheId: Int,
        fecha: String,
        hora: String,
        motivo: String,
        descripcion: String
    ): Boolean = _remoteDataSource.createCita(tallerId,cocheId, fecha, hora, motivo,descripcion)
}
