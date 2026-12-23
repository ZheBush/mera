package com.mera.database.mapper

import com.mera.database.entity.SessionLogEntity
import com.mera.model.analytics.SessionLog

fun SessionLogEntity.toDomain(): SessionLog {
    return SessionLog(
        id = this.id,
        packageName = this.packageName,
        appName = this.appName,
        startedAtEpochMs = this.startedAtEpochMs,
        durationMs = this.durationMs,
        dayEpochDay = this.dayEpochDay,
        wasCanceledOnInterceptor = this.wasCanceledOnInterceptor
    )
}

fun SessionLog.toEntity(): SessionLogEntity {
    return SessionLogEntity(
        id = this.id,
        packageName = this.packageName,
        appName = this.appName,
        startedAtEpochMs = this.startedAtEpochMs,
        durationMs = this.durationMs,
        dayEpochDay = this.dayEpochDay,
        wasCanceledOnInterceptor = this.wasCanceledOnInterceptor
    )
}
