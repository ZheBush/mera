package com.mera.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "session_logs",
    indices = [Index("dayEpochDay"), Index("packageName")]
)
data class SessionLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val packageName: String,
    val appName: String,
    val startedAtEpochMs: Long,
    val durationMs: Long,
    val dayEpochDay: Long,
    val wasCanceledOnInterceptor: Boolean
)