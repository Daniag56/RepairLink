package com.revup.features.chattaller.data.local

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update

@Dao
interface MensajeDao {
    @Insert
    suspend fun insert(mensaje: MensajeEntity)

    @Update
    suspend fun update(mensaje: MensajeEntity)

    @Delete
    suspend fun delete(mensaje: MensajeEntity)

    @Query("SELECT * FROM mensaje WHERE cocheId = :cocheId ORDER BY id")
    suspend fun getByCoche(cocheId: Int): List<MensajeEntity>
}
