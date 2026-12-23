package com.mera.model.analytics

data class SessionLog(
    val id: Long = 0,
    val packageName: String,
    val appName: String,
    val startedAtEpochMs: Long,
    val durationMs: Long,
    val dayEpochDay: Long,
    val wasCanceledOnInterceptor: Boolean = false
)