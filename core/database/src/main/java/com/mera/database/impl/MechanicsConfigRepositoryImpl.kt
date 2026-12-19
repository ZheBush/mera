package com.mera.database.impl

import com.mera.common.IoDispatcher
import com.mera.database.repository.MechanicsConfigRepository
import com.mera.database.dao.MechanicsConfigDao
import com.mera.database.mapper.toDomain
import com.mera.database.mapper.toEntity
import com.mera.model.MechanicsConfig
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MechanicsConfigRepositoryImpl @Inject constructor(
    private val mechanicsConfigDao: MechanicsConfigDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : MechanicsConfigRepository {

    override suspend fun observeConfig(): MechanicsConfig = mechanicsConfigDao.observeConfig().toDomain()

    override suspend fun updateConfig(config: MechanicsConfig) =
        withContext(ioDispatcher) {
            mechanicsConfigDao.upsert(config.toEntity())
        }
}