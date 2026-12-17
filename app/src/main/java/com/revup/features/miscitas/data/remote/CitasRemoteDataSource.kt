package com.revup.features.miscitas.data.remote

interface CitasRemoteDataSource {
    suspend fun createCita(
        tallerId: Int,
        cocheId: Int,
        fecha: String,
        hora: String,
        motivo: String,
        descripcion: String,
    ): Boolean
}