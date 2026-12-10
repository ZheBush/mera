package com.mera.domain.usecase.timer

import com.mera.domain.controller.TimerController
import javax.inject.Inject

class StopTimerUseCase @Inject constructor(
    private val stopTimerController: TimerController
) {
    operator fun invoke() {
        stopTimerController.stop()
    }
}