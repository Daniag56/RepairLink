package com.revup.features.talleres.data.remote

import com.revup.core.remote.RepairLinkApi
import com.revup.features.talleres.data.Taller
import java.io.IOException
import javax.inject.Inject

class TalleresRemoteDataSourceImpl @Inject constructor(
    private val _api: RepairLinkApi
) : TalleresRemoteDataSource {

    override suspend fun readAllTalleres(): List<Taller> {
        val respuesta = _api.readAllTalleres()
        val talleres = respuesta.body()

        if (!respuesta.isSuccessful || talleres == null) {
            throw IOException("La API respondio ${respuesta.code()}")
        }
        return talleres.map { it.toModel() }
        }
    }
