package com.mera.common.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.mera.common.theme.MeraForestGreen
import com.mera.common.theme.MeraMutedText
import com.mera.common.theme.MeraSageCard

@Composable
fun NavigationBar(items: List<NavItem>) {
    NavigationBar(
        containerColor = Color(0xFFFAF9F5),
        contentColor = MeraForestGreen
    ) {
        items.forEach { item ->
            NavigationBarItem(
                selected = item.selected,
                onClick = item.onClick,
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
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