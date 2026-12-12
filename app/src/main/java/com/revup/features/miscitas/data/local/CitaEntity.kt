package com.revup.features.miscitas.data.local

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey
import com.revup.features.miscoches.data.local.CocheEntity

@Entity(
    tableName = "cita",
    foreignKeys = [
        ForeignKey(
            entity = CocheEntity::class,
            parentColumns = ["id"],
            childColumns = ["cocheId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("cocheId")]
)
data class CitaEntity(
    @PrimaryKey
    val id: Int,
    val cocheId: Int,
    val taller: String,
    val fecha: String,
    val hora: String,
    val motivo: String,
    val estado: String
)
