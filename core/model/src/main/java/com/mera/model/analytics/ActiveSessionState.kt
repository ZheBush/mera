package com.mera.model.analytics

data class ActiveSessionState(
    val packageName: String? = null,
    val appName: String? = null,
    val startedAtElapsedRealtimeMs: Long? = null,
    val startedAtEpochMs: Long? = null,
    val isRunning: Boolean = false
)