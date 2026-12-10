package com.mera.domain.usecase

import com.mera.database.AppConfigRepository
import com.mera.database.SessionManagerRepository
import com.mera.domain.AppLaunchActions
import javax.inject.Inject

class HandleAppLaunchUseCase @Inject constructor(
    private val appConfigRepository: AppConfigRepository,
    private val sessionManagerRepository: SessionManagerRepository
) {
    suspend operator fun invoke(packageName: String): AppLaunchActions? {
        val config = appConfigRepository.getAppConfig(packageName) ?: return null
        if (!config.isSelected) return null

        sessionManagerRepository.startActiveSession(packageName)

        return AppLaunchActions(
            shouldShowInterceptor = config.isInterceptorEnabled,
            shouldEnableGrayscale = config.isGrayscaleEnabled,
            shouldTimer = config.isTimerEnabled
        )
    }
}