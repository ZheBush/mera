package com.mera.feature.home.impl

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HomeRoute(
    onOpenMethodsInfo: () -> Unit = {},
    onOpenFaq: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        isEnabled = state.isEnabled,
        monitoredAppsCount = state.monitoredAppsCount,
        onToggleEnabled = viewModel::onToggleEnabled,
        onOpenMethodsInfo = onOpenMethodsInfo,
        onOpenFaq = onOpenFaq
    )
}