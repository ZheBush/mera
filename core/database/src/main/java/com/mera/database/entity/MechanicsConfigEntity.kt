package com.mera.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mechanics_config")
data class MechanicsConfigEntity(
    @PrimaryKey val id: Int = 1,
    val isInterceptorEnabled: Boolean = true,
    val interceptorDuration: Int = 10,
    val isTimerEnabled: Boolean = true,
    val isGrayscaleEnabled: Boolean = false
)