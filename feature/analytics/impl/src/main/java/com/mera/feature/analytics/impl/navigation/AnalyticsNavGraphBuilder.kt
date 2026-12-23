package com.mera.feature.analytics.impl.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.mera.feature.analytics.api.ANALYTICS_ROUTE
import com.mera.feature.analytics.impl.AnalyticsRoute
import com.mera.feature.analytics.impl.AnalyticsScreen

fun NavGraphBuilder.analyticsScreen() {
    composable(route = ANALYTICS_ROUTE) {
        AnalyticsRoute()
    }
}