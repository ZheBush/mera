package com.mera.model

data class MechanicsConfig(
    val isInterceptorEnabled: Boolean = true,
    val interceptorDuration: Int = 10,
    val isTimerEnabled: Boolean = true,
    val isGrayscaleEnabled: Boolean = false
)