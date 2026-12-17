package com.revup.features.miscitas.data.repository

import com.revup.features.miscitas.data.Cita

interface CitasRepository {
    suspend fun readAllCitas(): List<Cita>

    suspend fun createCita(
        tallerId: Int,
        cocheId: Int,
        fecha: String,
        hora: String,
        motivo: String,
        descripcion: String
    ): Boolean
}
