package com.revup.features.miscoches.data.remote

import com.revup.core.remote.RepairLinkApi
import com.revup.features.miscoches.data.local.CocheEntity
import retrofit2.HttpException
import javax.inject.Inject

class CochesRemoteDataSourceImpl @Inject constructor(
    private val api: RepairLinkApi
) : CochesRemoteDataSource {

    override suspend fun readAllCoches(): List<CocheEntity> {
        val response = api.readAllCoches()

        if (!response.isSuccessful) {
            throw HttpException(response)
        }

        return response.body().orEmpty().map { it.toEntity() }
    }
}
