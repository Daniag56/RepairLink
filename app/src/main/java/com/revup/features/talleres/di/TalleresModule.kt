package com.revup.features.talleres.di

import com.revup.features.talleres.data.remote.TalleresRemoteDataSource
import com.revup.features.talleres.data.remote.TalleresRemoteDataSourceImpl
import com.revup.features.talleres.data.repository.TallerRepositoryImpl
import com.revup.features.talleres.data.repository.TalleresRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
interface TalleresModule {

    @Binds
    @Singleton
    fun bindsTallerRepository(r: TallerRepositoryImpl): TalleresRepository


    @Binds
    @Singleton
    fun  bindsTalleresRemoteDataSource(ds: TalleresRemoteDataSourceImpl): TalleresRemoteDataSource
}