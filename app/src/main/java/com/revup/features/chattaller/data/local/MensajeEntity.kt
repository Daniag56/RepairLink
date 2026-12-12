package com.revup.features.chattaller.data.local

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey
import com.revup.features.miscoches.data.local.CocheEntity

@Entity(
    tableName = "mensaje",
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
data class MensajeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val cocheId: Int,
    val texto: String,
    val deTaller: Boolean,
    val hora: String
)
