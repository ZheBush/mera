package com.mera.database.impl

import com.mera.database.repository.AppConfigRepository
import com.mera.database.dao.AppConfigDao
import com.mera.database.entity.AppConfigEntity
import com.mera.database.mapper.toDomain
import com.mera.database.mapper.toEntity
import com.mera.model.AppConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppConfigRepositoryImpl @Inject constructor(
    private val appConfigDao: AppConfigDao
) : AppConfigRepository {

    private val seedLock = Mutex()
    @Volatile
    private var isSeeded = false

    override fun observeAllApps(): Flow<List<AppConfig>> =
        flow {
            ensureSeeded()
            emitAll(
                appConfigDao.observeAllApps().map { entities ->
                    entities.map { it.toDomain() }
                }
            )
        }.flowOn(Dispatchers.IO)

    override fun observeMonitoredApps(): Flow<List<AppConfig>> =
        flow {
            ensureSeeded()
            emitAll(
                appConfigDao.observeSelectedApps().map { entities ->
                    entities.map { it.toDomain() }
                }
            )
        }.flowOn(Dispatchers.IO)

    override suspend fun getAppConfig(packageName: String): AppConfig? =
        withContext(Dispatchers.IO) {
            ensureSeeded()
            appConfigDao.getAppConfig(packageName)?.toDomain()
        }

    override suspend fun upsertAppConfig(config: AppConfig) =
        withContext(Dispatchers.IO) {
            appConfigDao.upsertAppConfig(config.toEntity())
        }

    override suspend fun setAppSelected(packageName: String, isSelected: Boolean) =
        withContext(Dispatchers.IO) {
            appConfigDao.setSelected(packageName, isSelected)
        }

    private suspend fun ensureSeeded() {
        if (isSeeded) return
        seedLock.withLock {
            if (isSeeded) return
            appConfigDao.insertIfAbsent(
                listOf(
                    AppConfigEntity(
                        packageName = "com.instagram.android",
                        appName = "Instagram",
                        isSelected = false
                    ),
                    AppConfigEntity(
                        packageName = "com.zhiliaoapp.musically",
                        appName = "TikTok",
                        isSelected = false
                    ),
                    AppConfigEntity(
                        packageName = "com.google.android.youtube",
                        appName = "YouTube",
                        isSelected = false
                    ),
                    AppConfigEntity(
                        packageName = "com.reddit.frontpage",
                        appName = "Reddit",
                        isSelected = false
                    ),
                    AppConfigEntity(
                        packageName = "com.vkontakte.android",
                        appName = "VK",
                        isSelected = false
                    )
                )
            )
            isSeeded = true
        }
    }
}
