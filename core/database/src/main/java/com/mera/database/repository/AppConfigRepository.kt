package com.mera.database.repository

import com.mera.model.AppConfig
import kotlinx.coroutines.flow.Flow

interface AppConfigRepository {
    fun observeAllApps(): Flow<List<AppConfig>>
    fun observeMonitoredApps(): Flow<List<AppConfig>>
    suspend fun getAppConfig(packageName: String): AppConfig?
    suspend fun upsertAppConfig(config: AppConfig)
    suspend fun setAppSelected(packageName: String, isSelected: Boolean)
}