package com.revup.features.miscitas.data.remote

interface CitasRemoteDataSource {
    suspend fun crearCita(cita: NuevaCitaDto): CitaDto
}