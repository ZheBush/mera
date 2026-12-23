package com.mera.model.analytics

enum class AnalyticsRange(val days: Int, val label: String) {
    TODAY(1, "Сегодня"),
    WEEK(7, "7 дней")
}