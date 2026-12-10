package com.mera.domain.usecase.interceptor

import com.mera.database.AppConfigRepository
import com.mera.database.AppStateRepository
import com.mera.domain.usecase.grayscale.SetGrayscaleUseCase
import javax.inject.Inject

class OnInterceptorPassedUseCase @Inject constructor(
    private val appStateRepository: AppStateRepository,
    private val appConfigRepository: AppConfigRepository,
    private val setGrayscaleUseCase: SetGrayscaleUseCase
) {
    suspend operator fun invoke(targetPackage: String) {
        if (!appStateRepository.getIsEnabled()) return

        val config = appConfigRepository.getAppConfig(targetPackage)
        if (config?.isGrayscaleEnabled == true) {
            setGrayscaleUseCase(true)
        }
    }
}