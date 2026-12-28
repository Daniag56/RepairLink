package com.revup.features.talleres.data.repository
import com.revup.features.talleres.data.Taller
interface TalleresRepository {
    suspend fun readAllTalleres(): List<Taller>
    suspend fun readTaller(id: Int): Taller?
}