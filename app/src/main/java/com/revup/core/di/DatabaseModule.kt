package com.revup.core.di

import android.content.Context
import androidx.room3.Room
import com.revup.core.data.local.RepairLinkDatabase
import com.revup.features.chattaller.data.local.MensajeDao
import com.revup.features.miscitas.data.local.CitaDao
import com.revup.features.miscoches.data.local.CocheDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RepairLinkDatabase {
        return Room.databaseBuilder<RepairLinkDatabase>(
            context = context,
            name = "repairlink_db"
        ).build()
    }

    @Provides
    fun provideCocheDao(db: RepairLinkDatabase): CocheDao {
        return db.cocheDao()
    }

    @Provides
    fun provideCitaDao(db: RepairLinkDatabase): CitaDao {
        return db.citaDao()
    }

    @Provides
    fun provideMensajeDao(db: RepairLinkDatabase): MensajeDao {
        return db.mensajeDao()
    }
}
