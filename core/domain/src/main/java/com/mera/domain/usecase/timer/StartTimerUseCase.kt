package com.mera.domain.usecase.timer

import com.mera.domain.controller.TimerController
import javax.inject.Inject

class StartTimerUseCase @Inject constructor(
    private val stopwatchController: TimerController
) {
    operator fun invoke(targetPackage: String) {
        stopwatchController.start(targetPackage)
    }
}