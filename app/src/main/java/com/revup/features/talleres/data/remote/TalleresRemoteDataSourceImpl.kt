package com.revup.features.talleres.data.remote

import com.revup.core.remote.RepairLinkApi
import com.revup.features.talleres.data.Taller
import javax.inject.Inject

class TalleresRemoteDataSourceImpl @Inject constructor(
    private val _api: RepairLinkApi
) : TalleresRemoteDataSource {

    override suspend fun readAllTalleres(): List<Taller> {
        val response = _api.readAllTalleres()

        if (response.isSuccessful) {
            val body = response.body()
            if (body == null){
                return  emptyList()
            }
            return body.map { it.toModel()}
        }
        return emptyList()
        }
    }
