package com.revup.features.miscoches.data.repository

import com.revup.core.data.local.DatosDeEjemplo
import com.revup.features.miscoches.data.Coche
import com.revup.features.miscoches.data.local.CocheDao
import com.revup.features.miscoches.data.local.toModel
import javax.inject.Inject

class CochesRepositoryImpl @Inject constructor(
    private val cocheDao: CocheDao,
    private val datosDeEjemplo: DatosDeEjemplo
) : CochesRepository {

    override suspend fun readAllCoches(): List<Coche> {
        datosDeEjemplo.guardarSiFaltan()
        return cocheDao.getAll().map { it.toModel() }
    }
}
