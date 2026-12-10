package com.mera.domain.di.module

import com.mera.database.AppConfigRepository
import com.mera.database.SessionManagerRepository
import com.mera.domain.usecase.HandleAppExitUseCase
import com.mera.domain.usecase.HandleAppLaunchUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object HandleAppModule {

    @Provides
    fun provideHandleAppLaunchUseCase(
        appConfigRepository: AppConfigRepository,
        sessionManagerRepository: SessionManagerRepository
    ): HandleAppLaunchUseCase = HandleAppLaunchUseCase(
        appConfigRepository,
        sessionManagerRepository
    )

    @Provides
    fun provideHandleAppExitUseCase(
        sessionManagerRepository: SessionManagerRepository
    ): HandleAppExitUseCase = HandleAppExitUseCase(
        sessionManagerRepository
    )
}