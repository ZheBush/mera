package com.mera.feature.analytics.impl

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mera.database.repository.AnalyticsRepository
import com.mera.database.repository.SessionTimerRepository
import com.mera.feature.analytics.api.AnalyticsUiState
import com.mera.model.analytics.AnalyticsRange
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val analyticsRepository: AnalyticsRepository,
    private val sessionTimerRepository: SessionTimerRepository
) : ViewModel() {

    private val range = MutableStateFlow(AnalyticsRange.TODAY)

    val uiState: StateFlow<AnalyticsUiState> = combine(
        analyticsRepository.observeSummary(AnalyticsRange.WEEK),
        sessionTimerRepository.activeSession
    ) { summary, activeSession ->
        AnalyticsUiState(
            range = AnalyticsRange.WEEK,
            summary = summary,
            activeSession = activeSession
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AnalyticsUiState(range = AnalyticsRange.WEEK)
    )

    fun selectRange(newRange: AnalyticsRange) {
        range.value = newRange
    }
}