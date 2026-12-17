package com.revup.features.miscitas.data.repository

import com.revup.features.miscitas.data.Cita
import com.revup.features.miscitas.data.local.CitaDao
import com.revup.features.miscitas.data.local.toModel
import javax.inject.Inject

class CitasRepositoryImpl @Inject constructor(
    private val citaDao: CitaDao
) : CitasRepository {

    override suspend fun readAllCitas(): List<Cita> {
        return citaDao.getAll().map { it.toModel() }
    }
}
