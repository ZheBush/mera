package com.feature.apps.impl.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.feature.apps.api.APPS_ROUTE
import com.feature.apps.impl.AppsRoute
import com.feature.apps.impl.AppsScreen

fun NavGraphBuilder.appsScreen() {
    composable(route = APPS_ROUTE) {
        AppsRoute()
    }
}