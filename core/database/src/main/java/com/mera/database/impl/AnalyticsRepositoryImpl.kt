package com.mera.database.impl

import android.util.Log
import com.mera.database.dao.SessionLogDao
import com.mera.database.mapper.toEntity
import com.mera.database.repository.AnalyticsRepository
import com.mera.database.repository.AppConfigRepository
import com.mera.model.analytics.AnalyticsRange
import com.mera.model.analytics.AnalyticsSummary
import com.mera.model.analytics.AppUsageSummary
import com.mera.model.analytics.SessionLog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnalyticsRepositoryImpl @Inject constructor(
    private val sessionLogDao: SessionLogDao,
    private val appConfigRepository: AppConfigRepository
) : AnalyticsRepository {

    override suspend fun recordSession(log: SessionLog) = withContext(Dispatchers.IO) {
        if (log.durationMs < 1_000L && !log.wasCanceledOnInterceptor) return@withContext
        val entity = log.toEntity()
        Log.d("analytics logger", "entity to insert: $entity")
        sessionLogDao.insert(entity)
        Log.d("analytics logger", "last logs after insert: ${sessionLogDao.debugLastLogs()}")
    }

    override fun observeSummary(range: AnalyticsRange): Flow<AnalyticsSummary> {
        val today = LocalDate.now()
        val toDay = today.toEpochDay()
        val fromDay = today.minusDays((range.days - 1).toLong()).toEpochDay()

        return combine(
            sessionLogDao.observeUsageByApp(fromDay, toDay),
            sessionLogDao.observeDailyTotals(fromDay, toDay),
            sessionLogDao.observeCanceledCount(fromDay, toDay),
            appConfigRepository.observeAllApps()
        ) { byAppRaw, dailyRaw, canceledCount, configs ->
            val namesByPkg = configs.associate { it.packageName to it.appName }
            Log.d("analytics logger", "byAppRaw: ${byAppRaw}")
            Log.d("analytics logger", "dailyRaw: ${dailyRaw}")
            Log.d("analytics logger", "canceledCount: ${canceledCount}")
            Log.d("analytics logger", "configs: ${configs}")
            val byApp = byAppRaw.map { tuple ->
                Log.d("analytics logger", "sessions count in repo impl: ${tuple.sessionsCount}")
                AppUsageSummary(
                    packageName = tuple.packageName,
                    appName = namesByPkg[tuple.packageName]?.ifBlank { null } ?: tuple.appName,
                    totalDurationMs = tuple.totalDurationMs,
                    sessionsCount = tuple.sessionsCount
                )
            }

            val totalsMap = dailyRaw.associate { it.dayEpochDay to it.totalDurationMs }
            val dailyTotals = (fromDay..toDay).map { day ->
                day to (totalsMap[day] ?: 0L)
            }

            AnalyticsSummary(
                totalDurationMs = byApp.sumOf { it.totalDurationMs },
                sessionsCount = byApp.sumOf { it.sessionsCount },
                canceledCount = canceledCount,
                byApp = byApp,
                dailyTotalsMs = dailyTotals
            )
        }.flowOn(Dispatchers.IO)
    }
}