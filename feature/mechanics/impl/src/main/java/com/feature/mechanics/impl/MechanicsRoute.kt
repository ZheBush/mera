package com.feature.mechanics.impl

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MechanicsRoute(
    viewModel: MechanicsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    MechanicsScreen(
        state = state,
        onTogglePauseBeforeOpen = viewModel::setPauseBeforeOpen,
        onChangePauseDuration = viewModel::changePauseDuration,
        onToggleStopwatch = viewModel::setStopwatchEnabled,
        onToggleGrayscale = viewModel::setGrayscaleEnabled,
        onToggleFeedPause = viewModel::setFeedPauseEnabled,
        onChangeVideosBetweenPauses = viewModel::changeVideosBetweenPauses
    )
}