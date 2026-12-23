package com.mera.database.impl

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
        sessionLogDao.insert(log.toEntity())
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
            val byApp = byAppRaw.map { tuple ->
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