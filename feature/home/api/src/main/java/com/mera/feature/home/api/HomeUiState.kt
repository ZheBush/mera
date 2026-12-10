package com.mera.feature.home.api

data class HomeUiState(
    val isEnabled: Boolean = false,
    val monitoredAppsCount: Int = 3
)