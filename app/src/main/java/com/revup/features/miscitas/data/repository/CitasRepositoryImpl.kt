package com.revup.features.miscitas.data.repository

import com.revup.core.data.local.DatosDeEjemplo
import com.revup.features.miscitas.data.Cita
import com.revup.features.miscitas.data.local.CitaDao
import com.revup.features.miscitas.data.local.toModel
import javax.inject.Inject

class CitasRepositoryImpl @Inject constructor(
    private val citaDao: CitaDao,
    private val datosDeEjemplo: DatosDeEjemplo
) : CitasRepository {

    override suspend fun readAllCitas(): List<Cita> {
        datosDeEjemplo.guardarSiFaltan()
        return citaDao.getAll().map { it.toModel() }
    }
}
