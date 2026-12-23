package com.mera.feature.analytics.api

import com.mera.model.analytics.ActiveSessionState
import com.mera.model.analytics.AnalyticsRange
import com.mera.model.analytics.AnalyticsSummary

data class AnalyticsUiState(
    val range: AnalyticsRange = AnalyticsRange.TODAY,
    val summary: AnalyticsSummary = AnalyticsSummary(),
    val activeSession: ActiveSessionState = ActiveSessionState()
)