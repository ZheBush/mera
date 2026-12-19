package com.mera.database.mapper

import com.mera.database.entity.AppConfigEntity
import com.mera.model.AppConfig

fun AppConfigEntity.toDomain() = AppConfig(
    packageName = packageName,
    appName = appName,
    isSelected = isSelected
)

fun AppConfig.toEntity() = AppConfigEntity(
    packageName = packageName,
    appName = appName,
    isSelected = isSelected
)