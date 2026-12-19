package com.mera.database.repository

import kotlinx.coroutines.flow.Flow

interface AppStateRepository {
    fun observeIsEnabled(): Flow<Boolean>
    suspend fun getIsEnabled(): Boolean
    suspend fun setEnabled(enabled: Boolean)
}