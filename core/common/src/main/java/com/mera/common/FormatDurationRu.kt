package com.mera.common

fun formatDurationRu(durationMs: Long): String {
    val totalMinutes = (durationMs / 60_000L).coerceAtLeast(0L)
    val hours = totalMinutes / 60L
    val minutes = totalMinutes % 60L
    return when {
        hours > 0 -> "$hours ч ${minutes.toString().padStart(2, '0')} мин"
        else -> "$minutes мин"
    }
}