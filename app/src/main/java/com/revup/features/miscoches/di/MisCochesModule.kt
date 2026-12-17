package com.revup.features.miscoches.di

import com.revup.features.miscoches.data.remote.CochesRemoteDataSource
import com.revup.features.miscoches.data.remote.CochesRemoteDataSourceImpl
import com.revup.features.miscoches.data.repository.CochesRepository
import com.revup.features.miscoches.data.repository.CochesRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface MisCochesModule {

    @Binds
    @Singleton
    fun bindsCochesRepository(r: CochesRepositoryImpl): CochesRepository

    @Binds
    @Singleton
    fun bindsCochesRemoteDataSource(ds: CochesRemoteDataSourceImpl): CochesRemoteDataSource
}
