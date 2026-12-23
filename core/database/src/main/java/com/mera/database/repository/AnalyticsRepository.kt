package com.mera.database.repository

import com.mera.model.analytics.AnalyticsRange
import com.mera.model.analytics.AnalyticsSummary
import com.mera.model.analytics.SessionLog
import kotlinx.coroutines.flow.Flow

interface AnalyticsRepository {
    suspend fun recordSession(log: SessionLog)
    fun observeSummary(range: AnalyticsRange = AnalyticsRange.WEEK): Flow<AnalyticsSummary>
}