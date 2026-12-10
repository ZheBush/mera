package com.mera.feature.home.impl.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.mera.feature.home.api.HOME_ROUTE
import com.mera.feature.home.impl.HomeRoute

fun NavGraphBuilder.homeScreen(
    onOpenMethodsInfo: () -> Unit = {},
    onOpenFaq: () -> Unit = {}
) {
    composable(route = HOME_ROUTE) {
        HomeRoute(
            onOpenMethodsInfo = onOpenMethodsInfo,
            onOpenFaq = onOpenFaq
        )
    }
}