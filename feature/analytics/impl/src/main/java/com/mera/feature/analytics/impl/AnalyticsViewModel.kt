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

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<AnalyticsUiState> = range
        .flatMapLatest { selectedRange ->
            combine(
                analyticsRepository.observeSummary(selectedRange),
                sessionTimerRepository.activeSession
            ) { summary, session ->
                Log.d("analytics logger", "canceled count: ${summary.canceledCount}")
                Log.d("analytics logger", "sessions count: ${summary.sessionsCount}")
                AnalyticsUiState(
                    range = selectedRange,
                    summary = summary,
                    activeSession = session
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = AnalyticsUiState()
        )

    fun selectRange(newRange: AnalyticsRange) {
        range.value = newRange
    }
}