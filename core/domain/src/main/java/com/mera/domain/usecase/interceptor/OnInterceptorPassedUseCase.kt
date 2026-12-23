package com.mera.domain.usecase.interceptor

import com.mera.database.repository.AppConfigRepository
import com.mera.database.repository.AppStateRepository
import com.mera.database.repository.MechanicsConfigRepository
import com.mera.domain.usecase.grayscale.SetGrayscaleUseCase
import com.mera.domain.usecase.timer.StartTimerUseCase
import javax.inject.Inject

class OnInterceptorPassedUseCase @Inject constructor(
    private val appStateRepository: AppStateRepository,
    private val appConfigRepository: AppConfigRepository,
    private val mechanicsConfigRepository: MechanicsConfigRepository,
    private val setGrayscaleUseCase: SetGrayscaleUseCase,
    private val startTimerUseCase: StartTimerUseCase
) {
    suspend operator fun invoke(targetPackage: String) {
        if (!appStateRepository.getIsEnabled()) return

        val appConfig = appConfigRepository.getAppConfig(targetPackage)
        if (appConfig?.isSelected != true) return

        val mechanics = mechanicsConfigRepository.observeConfig()
        if (mechanics.isGrayscaleEnabled) {
            setGrayscaleUseCase(true)
        }
        if (mechanics.isTimerEnabled) {
            startTimerUseCase(targetPackage)
        }
    }
}