package com.revup.features.miscoches.data.repository

import com.revup.features.miscoches.data.Coche
import com.revup.features.miscoches.data.local.CocheDao
import com.revup.features.miscoches.data.local.toModel
import com.revup.features.miscoches.data.remote.CochesRemoteDataSource
import javax.inject.Inject

class CochesRepositoryImpl @Inject constructor(
    private val remoteDataSource: CochesRemoteDataSource,
    private val cocheDao: CocheDao
) : CochesRepository {

    override suspend fun readAllCoches(): List<Coche> {
        try {
            val coches = remoteDataSource.readAllCoches()
            cocheDao.upsert(coches)
            cocheDao.deleteOthers(coches.map { it.id })
        } catch (e: Exception) {
            if (cocheDao.count() == 0) {
                throw e
            }
        }
        return cocheDao.getAll().map { it.toModel() }
    }
}
