package com.mera.database.di.module

import com.mera.database.impl.SessionTimerRepositoryImpl
import com.mera.database.repository.SessionTimerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TimerModule {

    @Binds
    @Singleton
    abstract fun bindSessionTimerRepository(
        impl: SessionTimerRepositoryImpl
    ): SessionTimerRepository
}