package com.mera.feature.home.api

import androidx.navigation.NavController
import androidx.navigation.NavOptions

const val HOME_ROUTE = "home"

fun NavController.navigateToHome(navOptions: NavOptions? = null) {
    navigate(HOME_ROUTE, navOptions)
}