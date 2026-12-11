package com.revup.features.talleres.data.remote

import com.revup.features.talleres.data.Taller

interface TalleresRemoteDataSource {
    suspend fun readAllTalleres(): List<Taller>
}