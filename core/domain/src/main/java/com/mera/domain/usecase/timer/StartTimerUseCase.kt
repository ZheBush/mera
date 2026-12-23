package com.mera.domain.usecase.timer

import com.mera.database.repository.AppConfigRepository
import com.mera.database.repository.SessionTimerRepository
import com.mera.domain.controller.TimerController
import javax.inject.Inject

class StartTimerUseCase @Inject constructor(
    private val stopwatchController: TimerController,
    private val sessionTimerRepository: SessionTimerRepository,
    private val appConfigRepository: AppConfigRepository
) {
    suspend operator fun invoke(targetPackage: String) {
        if (targetPackage.isBlank()) return

        val appName = appConfigRepository.getAppConfig(targetPackage)?.appName ?: targetPackage
        sessionTimerRepository.start(packageName = targetPackage, appName = appName)
        stopwatchController.start(targetPackage)
    }
}