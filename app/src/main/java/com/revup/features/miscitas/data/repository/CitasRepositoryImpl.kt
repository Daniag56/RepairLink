package com.revup.features.miscitas.data.repository

import com.revup.features.miscitas.data.Cita
import com.revup.features.miscitas.data.local.CitaDao
import com.revup.features.miscitas.data.local.toModel
import com.revup.features.miscitas.data.remote.CitasRemoteDataSource
import com.revup.features.miscitas.data.remote.NuevaCitaDto
import javax.inject.Inject

class CitasRepositoryImpl @Inject constructor(
    private val citaDao: CitaDao,
    private val _remoteDataSource: CitasRemoteDataSource
) : CitasRepository {

    override suspend fun readAllCitas(): List<Cita> {
        return citaDao.getAll().map { it.toModel() }
    }

    override suspend fun crearCita(cita: NuevaCitaDto){
        _remoteDataSource.crearCita(cita)
    }
}
