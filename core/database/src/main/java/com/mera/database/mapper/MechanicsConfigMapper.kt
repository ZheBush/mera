package com.mera.database.mapper

import com.mera.database.entity.MechanicsConfigEntity
import com.mera.model.MechanicsConfig

fun MechanicsConfig?.toEntity(): MechanicsConfigEntity {
    return MechanicsConfigEntity(
        isInterceptorEnabled = this?.isInterceptorEnabled ?: true,
        interceptorDuration = this?.interceptorDuration ?: 10,
        isTimerEnabled = this?.isTimerEnabled ?: true,
        isGrayscaleEnabled = this?.isGrayscaleEnabled ?: false
    )
}

fun MechanicsConfigEntity?.toDomain(): MechanicsConfig {
    return MechanicsConfig(
        isInterceptorEnabled = this?.isInterceptorEnabled ?: true,
        interceptorDuration = this?.interceptorDuration ?: 10,
        isTimerEnabled = this?.isTimerEnabled ?: true,
        isGrayscaleEnabled = this?.isGrayscaleEnabled ?: false
    )
}