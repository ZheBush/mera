package com.feature.mechanics.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.feature.mechanics.api.MechanicsUiState
import com.mera.database.AppConfigRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MechanicsViewModel @Inject constructor(
    private val appConfigRepository: AppConfigRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MechanicsUiState())
    val uiState: StateFlow<MechanicsUiState> = _uiState.asStateFlow()

    fun setPauseBeforeOpen(enabled: Boolean) {
        _uiState.update { it.copy(pauseBeforeOpenEnabled = enabled) }
        syncConfig()
    }

    fun changePauseDuration(delta: Int) {
        _uiState.update {
            it.copy(pauseDurationSeconds = (it.pauseDurationSeconds + delta).coerceIn(3, 60))
        }
    }

    fun setStopwatchEnabled(enabled: Boolean) {
        _uiState.update { it.copy(stopwatchEnabled = enabled) }
        syncConfig()
    }

    fun setGrayscaleEnabled(enabled: Boolean) {
        _uiState.update { it.copy(grayscaleEnabled = enabled) }
        syncConfig()
    }

    fun setFeedPauseEnabled(enabled: Boolean) {
        _uiState.update { it.copy(feedPauseEnabled = enabled) }
    }

    fun changeVideosBetweenPauses(delta: Int) {
        _uiState.update {
            it.copy(videosBetweenPauses = (it.videosBetweenPauses + delta).coerceIn(3, 50))
        }
    }

    private fun syncConfig() {
        val state = _uiState.value
        viewModelScope.launch {
            appConfigRepository.updateMechanics(
                interceptorEnabled = state.pauseBeforeOpenEnabled,
                timerEnabled = state.stopwatchEnabled,
                grayscaleEnabled = state.grayscaleEnabled
            )
        }
    }
}