package com.revup.features.miscitas.data.local

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Transaction
import androidx.room3.Update
import androidx.room3.Upsert
import androidx.room3.Query

@Dao
interface CitaDao {
    @Insert
    suspend fun insert(cita: CitaEntity)

    @Insert
    suspend fun insert(citas: List<CitaEntity>)

    @Upsert
    suspend fun upsert(cita: CitaEntity)

    @Update
    suspend fun update(cita: CitaEntity)

    @Delete
    suspend fun delete(cita: CitaEntity)

    @Transaction
    @Query("SELECT * FROM cita ORDER BY fecha, hora")
    suspend fun getAll(): List<CitaConCoche>

    @Query("SELECT * FROM cita WHERE id = :id")
    suspend fun getById(id: Int): CitaEntity?

    @Transaction
    @Query("SELECT * FROM cita WHERE id = :id")
    suspend fun  getConCocheById(id : Int): CitaConCoche?
}
