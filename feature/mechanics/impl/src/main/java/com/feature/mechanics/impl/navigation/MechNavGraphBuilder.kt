package com.feature.mechanics.impl.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.feature.mechanics.api.MECH_ROUTE
import com.feature.mechanics.impl.MechanicsRoute

fun NavGraphBuilder.mechanicsScreen() {
    composable(route = MECH_ROUTE) {
        MechanicsRoute()
    }
}