package com.mera.database.repository

import com.mera.model.MechanicsConfig

interface MechanicsConfigRepository {
    suspend fun observeConfig(): MechanicsConfig
    suspend fun updateConfig(config: MechanicsConfig)
}