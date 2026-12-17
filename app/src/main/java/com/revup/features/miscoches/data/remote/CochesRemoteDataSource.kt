package com.revup.features.miscoches.data.remote

import com.revup.features.miscoches.data.local.CocheEntity

interface CochesRemoteDataSource {
    suspend fun readAllCoches(): List<CocheEntity>
}
