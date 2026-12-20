package com.mera.domain.usecase

import android.util.Log
import com.mera.database.repository.AppConfigRepository
import com.mera.database.repository.MechanicsConfigRepository
import com.mera.database.repository.SessionManagerRepository
import com.mera.domain.AppLaunchActions
import javax.inject.Inject

class HandleAppLaunchUseCase @Inject constructor(
    private val appConfigRepository: AppConfigRepository,
    private val mechanicsConfigRepository: MechanicsConfigRepository,
    private val sessionManagerRepository: SessionManagerRepository
) {
    suspend operator fun invoke(packageName: String): AppLaunchActions? {
        Log.d("app config logger", "123")
        val config = appConfigRepository.getAppConfig(packageName) ?: return null
        Log.d("app config logger", config.toString())
        if (!config.isSelected) return null

        val mechanics = mechanicsConfigRepository.observeConfig()
        sessionManagerRepository.startActiveSession(packageName)

        return AppLaunchActions(
            shouldShowInterceptor = mechanics.isInterceptorEnabled,
            shouldEnableGrayscale = mechanics.isGrayscaleEnabled,
            shouldTimer = mechanics.isTimerEnabled
        )
    }
}
