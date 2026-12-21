package com.revup.features.miscitas.di

import com.revup.features.miscitas.data.remote.CitasRemoteDataSource
import com.revup.features.miscitas.data.remote.CitasRemoteDataSourceImpl
import com.revup.features.miscitas.data.repository.CitasRepository
import com.revup.features.miscitas.data.repository.CitasRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface MisCitasModule {

    @Binds
    @Singleton
    fun bindsCitasRepository(r: CitasRepositoryImpl): CitasRepository

    @Binds
    @Singleton
    fun bindsCitasRemoteDataSource(ds: CitasRemoteDataSourceImpl): CitasRemoteDataSource
}
