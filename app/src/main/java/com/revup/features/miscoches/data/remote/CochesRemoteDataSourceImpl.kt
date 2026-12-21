package com.revup.features.miscoches.data.remote

import com.revup.core.remote.RepairLinkApi
import com.revup.features.miscoches.data.local.CocheEntity
import java.io.IOException
import javax.inject.Inject

class CochesRemoteDataSourceImpl @Inject constructor(
    private val api: RepairLinkApi
) : CochesRemoteDataSource {

    override suspend fun readAllCoches(): List<CocheEntity> {
        val response = api.readAllCoches()

        if (!response.isSuccessful) {
            throw IOException("La API respondió ${response.code()}")
        }

        return response.body().orEmpty().map { it.toEntity() }
    }
}
