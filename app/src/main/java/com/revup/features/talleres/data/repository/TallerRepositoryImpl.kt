package com.revup.features.talleres.data.repository

import com.revup.features.talleres.data.Taller
import com.revup.features.talleres.data.remote.TalleresRemoteDataSource
import javax.inject.Inject

class TallerRepositoryImpl @Inject constructor(
    private val _remoteDataSource: TalleresRemoteDataSource
) : TalleresRepository {
    override suspend fun readAllTalleres(): List<Taller> = _remoteDataSource.readAllTalleres()
    override suspend fun readTaller(id: Int): Taller? {
        return _remoteDataSource.readAllTalleres().find { it.id == id }
    }
}