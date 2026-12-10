package com.mera.database.di.module

import com.mera.database.AppConfigRepository
import com.mera.database.SessionManagerRepository
import com.mera.database.impl.AppConfigRepositoryImpl
import com.mera.database.impl.SessionManagerRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataRepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAppConfigRepository(
        impl: AppConfigRepositoryImpl
    ): AppConfigRepository

    @Binds
    @Singleton
    abstract fun bindSessionManagerRepository(
        impl: SessionManagerRepositoryImpl
    ): SessionManagerRepository
}