package com.revup.features.miscoches.data.local

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import androidx.room3.Upsert

@Dao
interface CocheDao {
    @Insert
    suspend fun insert(coche: CocheEntity)

    @Insert
    suspend fun insert(coches: List<CocheEntity>)

    @Update
    suspend fun update(coche: CocheEntity)

    @Upsert
    suspend fun upsert(coches: List<CocheEntity>)

    @Query("DELETE FROM coche WHERE id NOT IN (:ids)")
    suspend fun deleteOthers(ids: List<Int>)

    @Query("DELETE FROM coche")
    suspend fun deleteAll()

    @Delete
    suspend fun delete(coche: CocheEntity)

    @Query("SELECT * FROM coche")
    suspend fun getAll(): List<CocheEntity>

    @Query("SELECT * FROM coche WHERE id = :id")
    suspend fun getById(id: Int): CocheEntity?

    @Query("SELECT COUNT(*) FROM coche")
    suspend fun count(): Int
}
