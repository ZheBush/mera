package com.feature.mechanics.impl

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.feature.mechanics.api.MechanicsUiState
import com.mera.database.repository.MechanicsConfigRepository
import com.mera.model.MechanicsConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject

@HiltViewModel
class MechanicsViewModel @Inject constructor(
    private val mechanicsConfigRepository: MechanicsConfigRepository
) : ViewModel() {

    private val activeStopwatchLabel = MutableStateFlow("TikTok · 04:32")
    private val mechanicsConfig = MutableStateFlow(MechanicsConfig())
    private val updateMutex = Mutex()

    val uiState: StateFlow<MechanicsUiState> = combine(
        mechanicsConfig,
        activeStopwatchLabel
    ) { config, stopwatchLabel ->
        MechanicsUiState(
            config = config,
            activeStopwatchLabel = stopwatchLabel
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MechanicsUiState()
    )

    init {
        viewModelScope.launch {
            updateMutex.withLock {
                mechanicsConfig.value = mechanicsConfigRepository.observeConfig()
            }
        }
    }

    fun setPauseBeforeOpen(enabled: Boolean) {
        update { copy(isInterceptorEnabled = enabled) }
    }

    fun changePauseDuration(delta: Int) {
        update {
            copy(interceptorDuration = (interceptorDuration + delta).coerceIn(3, 60))
        }
    }

    fun setStopwatchEnabled(enabled: Boolean) {
        update { copy(isTimerEnabled = enabled) }
    }

    fun setGrayscaleEnabled(enabled: Boolean) {
        update { copy(isGrayscaleEnabled = enabled) }
    }

    private fun update(transform: MechanicsConfig.() -> MechanicsConfig) {
        viewModelScope.launch {
            updateMutex.withLock {
                val updated = mechanicsConfig.value.transform()
                mechanicsConfigRepository.updateConfig(updated)
                mechanicsConfig.value = updated
            }
        }
    }
}