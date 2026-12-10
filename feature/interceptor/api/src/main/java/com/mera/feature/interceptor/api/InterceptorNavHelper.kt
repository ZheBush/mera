package com.mera.feature.interceptor.api

import androidx.navigation.NavController
import androidx.navigation.NavOptions

const val INTERCEPTOR_ROUTE = "home"

fun NavController.navigateToHome(navOptions: NavOptions? = null) {
    navigate(INTERCEPTOR_ROUTE, navOptions)
}