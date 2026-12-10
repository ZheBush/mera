package com.mera.myapplication.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.feature.apps.impl.AppsScreen
import com.feature.mechanics.impl.MechanicsRoute
import com.mera.common.navigation.MeraRoute
import com.mera.feature.home.impl.HomeRoute
import com.mera.common.theme.MeraCreamBackground
import com.mera.common.theme.MeraDarkText
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraSageCard
import com.mera.common.theme.MeraTheme
import com.mera.feature.analytics.impl.AnalyticsScreen

@Composable
fun MeraAppScaffold(
    onOpenMethodsInfo: () -> Unit = {},
    onOpenFaq: () -> Unit = {}
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val bottomDestinations = listOf(
        MeraRoute.Home,
        MeraRoute.Mechanics,
        MeraRoute.Apps,
        MeraRoute.Analytics
    )

    MeraTheme {
        Scaffold(
            containerColor = MeraCreamBackground,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0xFFFAF9F5),
                    contentColor = MeraDarkText
                ) {
                    bottomDestinations.forEach { dest ->
                        val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(dest.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(dest.icon, contentDescription = dest.label) },
                            label = { Text(dest.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MeraForestGreen,
                                selectedTextColor = MeraForestGreen,
                                indicatorColor = MeraSageCard,
                                unselectedIconColor = MeraMutedText,
                                unselectedTextColor = MeraMutedText
                            )
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = MeraRoute.Home.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(MeraRoute.Home.route) {
                    HomeRoute(
                        onOpenMethodsInfo = onOpenMethodsInfo,
                        onOpenFaq = onOpenFaq
                    )
                }
                composable(MeraRoute.Mechanics.route) {
                    MechanicsRoute()
                }
                composable(MeraRoute.Apps.route) {
                    AppsScreen()
                }
                composable(MeraRoute.Analytics.route) {
                    AnalyticsScreen()
                }
            }
        }
    }
}