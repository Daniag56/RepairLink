package com.revup.features.miscitas.data.repository

import com.revup.features.miscitas.data.Cita
import com.revup.features.miscitas.data.local.CitaDao
import com.revup.features.miscitas.data.local.toModel
import com.revup.features.miscitas.data.remote.CitasRemoteDataSource
import com.revup.features.miscitas.data.remote.NuevaCitaDto
import com.revup.features.miscitas.data.remote.toEntity
import javax.inject.Inject

class CitasRepositoryImpl @Inject constructor(
    private val citaDao: CitaDao,
    private val _remoteDataSource: CitasRemoteDataSource
) : CitasRepository {

    override suspend fun readAllCitas(): List<Cita> {
        return citaDao.getAll().map { it.toModel() }
    }

    override suspend fun readCita(id: Int): Cita? {
        return citaDao.getConCocheById(id)?.toModel()
    }
    override suspend fun crearCita(cita: NuevaCitaDto, taller: String): Int {
       val citaCreada = _remoteDataSource.crearCita(cita)
       citaDao.upsert(citaCreada.toEntity(taller))
       return citaCreada.id
    }
}
