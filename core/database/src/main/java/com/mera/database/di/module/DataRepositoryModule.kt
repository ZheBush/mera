package com.mera.database.di.module

import com.mera.database.impl.AnalyticsRepositoryImpl
import com.mera.database.repository.AppConfigRepository
import com.mera.database.repository.AppStateRepository
import com.mera.database.repository.MechanicsConfigRepository
import com.mera.database.repository.SessionManagerRepository
import com.mera.database.impl.AppConfigRepositoryImpl
import com.mera.database.impl.AppStateRepositoryImpl
import com.mera.database.impl.MechanicsConfigRepositoryImpl
import com.mera.database.impl.SessionManagerRepositoryImpl
import com.mera.database.impl.SessionTimerRepositoryImpl
import com.mera.database.repository.AnalyticsRepository
import com.mera.database.repository.SessionTimerRepository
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
    abstract fun bindAppStateRepository(
        impl: AppStateRepositoryImpl
    ): AppStateRepository

    @Binds
    @Singleton
    abstract fun bindAppConfigRepository(
        impl: AppConfigRepositoryImpl
    ): AppConfigRepository

    @Binds
    @Singleton
    abstract fun bindMechanicsConfigRepository(
        impl: MechanicsConfigRepositoryImpl
    ): MechanicsConfigRepository

    @Binds
    @Singleton
    abstract fun bindSessionManagerRepository(
        impl: SessionManagerRepositoryImpl
    ): SessionManagerRepository

    @Binds
    @Singleton
    abstract fun bindAnalyticsRepository(
        impl: AnalyticsRepositoryImpl
    ): AnalyticsRepository
}