package com.revup.features.miscoches.data.repository

import com.revup.features.miscoches.data.Coche

interface CochesRepository {
    suspend fun readAllCoches(): List<Coche>
}
