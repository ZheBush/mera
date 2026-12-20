package com.feature.apps.impl

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun AppsRoute(
    viewModel: AppsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    AppsScreen(
        state = state,
        onQueryChange = viewModel::onQueryChange,
        onToggleOnlySelected = viewModel::onToggleOnlySelected,
        onToggleApp = viewModel::onToggleApp
    )
}