package com.mera.model.analytics

data class AnalyticsSummary(
    val totalDurationMs: Long = 0L,
    val sessionsCount: Int = 0,
    val canceledCount: Int = 0,
    val byApp: List<AppUsageSummary> = emptyList(),
    val dailyTotalsMs: List<Pair<Long, Long>> = emptyList()
)