package com.mera.database.impl

import android.os.SystemClock
import com.mera.database.repository.SessionTimerRepository
import com.mera.model.analytics.ActiveSessionState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionTimerRepositoryImpl @Inject constructor() : SessionTimerRepository {

    private val _activeSession = MutableStateFlow(ActiveSessionState())
    override val activeSession: StateFlow<ActiveSessionState> = _activeSession.asStateFlow()

    private var accumulatedMs: Long = 0L

    override fun start(packageName: String, appName: String) {
        if (packageName.isBlank()) return

        val current = _activeSession.value
        if (current.packageName == packageName && current.isRunning) return

        if (current.packageName != null && current.packageName != packageName) {
            accumulatedMs = 0L
        }

        val nowElapsed = SystemClock.elapsedRealtime()
        val nowEpoch = System.currentTimeMillis()

        _activeSession.value = ActiveSessionState(
            packageName = packageName,
            appName = appName.ifBlank { packageName },
            startedAtElapsedRealtimeMs = nowElapsed,
            startedAtEpochMs = current.startedAtEpochMs ?: nowEpoch,
            isRunning = true
        )
    }

    override fun pause() {
        val current = _activeSession.value
        if (!current.isRunning) return

        val startElapsed = current.startedAtElapsedRealtimeMs
        if (startElapsed != null) {
            accumulatedMs += (SystemClock.elapsedRealtime() - startElapsed).coerceAtLeast(0L)
        }

        _activeSession.update {
            it.copy(
                startedAtElapsedRealtimeMs = null,
                isRunning = false
            )
        }
    }

    override fun resume() {
        val current = _activeSession.value
        if (current.isRunning || current.packageName == null) return

        _activeSession.update {
            it.copy(
                startedAtElapsedRealtimeMs = SystemClock.elapsedRealtime(),
                isRunning = true
            )
        }
    }

    override fun stopAndConsumeDurationMs(): Long? {
        val current = _activeSession.value
        if (current.packageName == null && !current.isRunning && accumulatedMs == 0L) {
            return null
        }

        val runningDelta = if (current.isRunning) {
            current.startedAtElapsedRealtimeMs?.let { start ->
                (SystemClock.elapsedRealtime() - start).coerceAtLeast(0L)
            } ?: 0L
        } else {
            0L
        }

        val totalDurationMs = accumulatedMs + runningDelta
        accumulatedMs = 0L
        _activeSession.value = ActiveSessionState()

        return totalDurationMs
    }
}