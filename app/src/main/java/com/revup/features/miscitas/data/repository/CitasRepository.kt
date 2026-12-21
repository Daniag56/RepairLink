package com.revup.features.miscitas.data.repository

import com.revup.features.miscitas.data.Cita
import com.revup.features.miscitas.data.remote.NuevaCitaDto


interface CitasRepository {
    suspend fun readAllCitas(): List<Cita>
    suspend fun readCita(id: Int): Cita?
    suspend fun crearCita(cita: NuevaCitaDto, taller: String): Int
}
