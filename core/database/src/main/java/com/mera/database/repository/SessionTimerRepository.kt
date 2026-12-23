package com.mera.database.repository

import com.mera.model.analytics.ActiveSessionState
import kotlinx.coroutines.flow.StateFlow

interface SessionTimerRepository {
    val activeSession: StateFlow<ActiveSessionState>
    fun start(packageName: String, appName: String)
    fun pause()
    fun resume()
    fun stopAndConsumeDurationMs(): Long?
}