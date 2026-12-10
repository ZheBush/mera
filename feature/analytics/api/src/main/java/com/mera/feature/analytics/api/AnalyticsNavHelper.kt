package com.mera.feature.analytics.api

import androidx.navigation.NavController
import androidx.navigation.NavOptions

const val ANALYTICS_ROUTE = "analytics"

fun NavController.navigateToHome(navOptions: NavOptions? = null) {
    navigate(ANALYTICS_ROUTE, navOptions)
}