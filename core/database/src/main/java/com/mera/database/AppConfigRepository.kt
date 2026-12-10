package com.mera.database

import com.mera.model.TargetAppConfig
import kotlinx.coroutines.flow.Flow

interface AppConfigRepository {
    suspend fun getAppConfig(packageName: String): TargetAppConfig?
    fun observeMonitoredApps(): Flow<List<TargetAppConfig>>
    fun updateMechanics(interceptorEnabled: Boolean, timerEnabled: Boolean, grayscaleEnabled: Boolean)
}