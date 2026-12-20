package com.feature.apps.api

import com.mera.model.AppConfig

data class AppsUiState(
    val isLoading: Boolean = true,
    val query: String = "",
    val onlySelected: Boolean = false,
    val apps: List<AppConfig> = emptyList()
) {
    val selectedCount: Int get() = apps.count { it.isSelected }
}