package com.mera.feature.home.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mera.database.repository.AppConfigRepository
import com.mera.database.repository.AppStateRepository
import com.mera.feature.home.api.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val appStateRepository: AppStateRepository,
    appConfigRepository: AppConfigRepository
) : ViewModel() {

    private val _events = Channel<HomeEvent>(Channel.BUFFERED)
    val events: Flow<HomeEvent> = _events.receiveAsFlow()

    val uiState: StateFlow<HomeUiState> = combine(
        appStateRepository.observeIsEnabled(),
        appConfigRepository.observeMonitoredApps()
    ) { enabled, monitoredApps ->
        HomeUiState(
            isEnabled = enabled,
            monitoredAppsCount = monitoredApps.size.coerceAtLeast(1)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    fun onToggleEnabled(enabled: Boolean) {
        viewModelScope.launch {
            appStateRepository.setEnabled(enabled)
        }
    }

    fun onOpenAccessibilitySettings() {
        _events.trySend(HomeEvent.OpenAccessibilitySettings)
    }

    fun onOpenOverlaySettings() {
        _events.trySend(HomeEvent.OpenOverlaySettings)
    }

    fun onOpenAppDetailsSettings() {
        _events.trySend(HomeEvent.OpenAppDetailsSettings)
    }

    fun onOpenUsageAccessSettings() {
        _events.trySend(HomeEvent.OpenUsageAccessSettings)
    }

    fun onOpenNotificationSettings() {
        _events.trySend(HomeEvent.OpenNotificationSettings)
    }
}