package com.mera.model

data class AppConfig(
    val packageName: String,
    val appName: String,
    val isSelected: Boolean = false
)