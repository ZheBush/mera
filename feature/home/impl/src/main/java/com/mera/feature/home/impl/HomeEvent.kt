package com.mera.feature.home.impl

sealed interface HomeEvent {
    data object OpenAccessibilitySettings : HomeEvent
    data object OpenOverlaySettings : HomeEvent
    data object OpenAppDetailsSettings : HomeEvent
    data object OpenUsageAccessSettings : HomeEvent
    data object OpenNotificationSettings : HomeEvent
}