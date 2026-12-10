package com.mera.common.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.ui.graphics.vector.ImageVector

sealed class MeraRoute(
    val route: String,
    val label: String,
    val icon: ImageVector
) { // TODO(change nav icons)
    data object Home : MeraRoute("home", "Главная", Icons.Outlined.Home)
    data object Mechanics : MeraRoute("mechanics", "Механики", Icons.Outlined.Build)
    data object Apps : MeraRoute("apps", "Приложения", Icons.AutoMirrored.Outlined.List)
    data object Analytics : MeraRoute("analytics", "Аналитика", Icons.Outlined.Info)
}