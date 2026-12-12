package com.revup.core.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.revup.features.chattaller.data.local.MensajeDao
import com.revup.features.chattaller.data.local.MensajeEntity
import com.revup.features.miscitas.data.local.CitaDao
import com.revup.features.miscitas.data.local.CitaEntity
import com.revup.features.miscoches.data.local.CocheDao
import com.revup.features.miscoches.data.local.CocheEntity

@Database(
    entities = [CocheEntity::class, CitaEntity::class, MensajeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class RepairLinkDatabase : RoomDatabase() {
    abstract fun cocheDao(): CocheDao
    abstract fun citaDao(): CitaDao
    abstract fun mensajeDao(): MensajeDao
}
