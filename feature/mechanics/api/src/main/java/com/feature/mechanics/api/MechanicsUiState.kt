package com.feature.mechanics.api

import com.mera.model.MechanicsConfig

data class MechanicsUiState(
    val config: MechanicsConfig = MechanicsConfig(),
    val activeStopwatchLabel: String = "TikTok · 04:32"
)