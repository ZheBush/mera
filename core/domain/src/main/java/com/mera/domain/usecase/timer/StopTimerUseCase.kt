package com.mera.domain.usecase.timer

import android.util.Log
import com.mera.database.repository.AnalyticsRepository
import com.mera.database.repository.SessionTimerRepository
import com.mera.domain.controller.TimerController
import com.mera.model.analytics.SessionLog
import java.time.Instant
import java.time.ZoneId
import javax.inject.Inject

class StopTimerUseCase @Inject constructor(
    private val timerController: TimerController,
    private val sessionTimerRepository: SessionTimerRepository,
    private val analyticsRepository: AnalyticsRepository
) {
    suspend operator fun invoke() {
        val session = sessionTimerRepository.activeSession.value
        val packageName = session.packageName

        val durationMs = sessionTimerRepository.stopAndConsumeDurationMs() ?: return

        if (packageName.isNullOrBlank()) return

        val startedAtMs = session.startedAtEpochMs ?: System.currentTimeMillis()
        val dayEpochDay = Instant.ofEpochMilli(startedAtMs)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
            .toEpochDay()

        Log.d("analytics logger", "duration of session in StopTimerUseCase: $durationMs")

        timerController.stop()

        analyticsRepository.recordSession(
            SessionLog(
                packageName = packageName,
                appName = session.appName ?: packageName,
                startedAtEpochMs = startedAtMs,
                durationMs = durationMs,
                dayEpochDay = dayEpochDay,
                wasCanceledOnInterceptor = false
            )
        )
    }
}
