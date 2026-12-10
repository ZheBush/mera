package com.mera.common.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val MeraCreamBackground = Color(0xFFF7F5EF)
val MeraSageCard = Color(0xFFE7EDE3)
val MeraWhiteCard = Color(0xFFFCFBF7)
val MeraForestGreen = Color(0xFF4C6855)
val MeraDarkText = Color(0xFF233027)
val MeraMutedText = Color(0xFF6B736C)
val MeraOutline = Color(0xFFD6DDD0)

val MeraLightColorScheme = lightColorScheme(
    primary = MeraForestGreen,
    onPrimary = Color.White,
    background = MeraCreamBackground,
    onBackground = MeraDarkText,
    surface = MeraWhiteCard,
    onSurface = MeraDarkText,
    surfaceVariant = MeraSageCard,
    onSurfaceVariant = MeraMutedText,
    outline = MeraOutline
)

@Composable
fun MeraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MeraLightColorScheme,
        content = content
    )
}