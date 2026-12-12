package com.revup.features.miscitas.data.repository

import com.revup.features.miscitas.data.Cita

interface CitasRepository {
    suspend fun readAllCitas(): List<Cita>
}
