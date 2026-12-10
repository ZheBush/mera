package com.feature.mechanics.api

import androidx.navigation.NavController
import androidx.navigation.NavOptions

const val MECH_ROUTE = "mechanics"

fun NavController.navigateToHome(navOptions: NavOptions? = null) {
    navigate(MECH_ROUTE, navOptions)
}