package com.mera.model.analytics

data class AppUsageTuple(
    val packageName: String,
    val appName: String,
    val totalDurationMs: Long,
    val sessionsCount: Int
)