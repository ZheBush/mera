package com.feature.mechanics.api

data class MechanicsUiState(
    val pauseBeforeOpenEnabled: Boolean = true,
    val pauseDurationSeconds: Int = 10,
    val stopwatchEnabled: Boolean = true,
    val activeStopwatchLabel: String = "TikTok · 04:32",
    val grayscaleEnabled: Boolean = true,
    val feedPauseEnabled: Boolean = true,
    val videosBetweenPauses: Int = 10
)