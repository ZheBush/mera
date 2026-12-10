package com.mera.feature.interceptor.di.module

import android.util.Log
import com.mera.domain.controller.InterceptorController
import com.mera.feature.interceptor.impl.InterceptorControllerImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class InterceptorModule {

    @Binds
    @Singleton
    abstract fun bindInterceptorController(
        impl: InterceptorControllerImpl
    ): InterceptorController

    @Qualifier
    @Retention(AnnotationRetention.BINARY)
    annotation class ApplicationScope

    @Module
    @InstallIn(SingletonComponent::class)
    object CoroutineScopesModule {

        @Provides
        @Singleton
        @ApplicationScope
        fun provideApplicationScope(): CoroutineScope {
            val handler = CoroutineExceptionHandler { _, throwable ->
                Log.e("ApplicationScope", "Unhandled coroutine error", throwable)
            }
            return CoroutineScope(SupervisorJob() + Dispatchers.Default + handler)
        }
    }
}