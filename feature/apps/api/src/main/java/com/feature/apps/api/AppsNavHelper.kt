package com.feature.apps.api

import androidx.navigation.NavController
import androidx.navigation.NavOptions

const val APPS_ROUTE = "apps"

fun NavController.navigateToHome(navOptions: NavOptions? = null) {
    navigate(APPS_ROUTE, navOptions)
}