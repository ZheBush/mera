package com.mera.feature.home.impl

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.core.net.toUri

@Composable
fun HomeRoute(
    onOpenMethodsInfo: () -> Unit = {},
    onOpenFaq: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            val intent = when (event) {
                HomeEvent.OpenAccessibilitySettings ->
                    Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                HomeEvent.OpenOverlaySettings ->
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        "package:${context.packageName}".toUri()
                    )
                HomeEvent.OpenAppDetailsSettings ->
                    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.fromParts("package", context.packageName, null)
                    }
                HomeEvent.OpenUsageAccessSettings ->
                    Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)
                HomeEvent.OpenNotificationSettings ->
                    Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
                        putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                    }
            }
            context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
    }

    HomeScreen(
        isEnabled = state.isEnabled,
        monitoredAppsCount = state.monitoredAppsCount,
        onToggleEnabled = viewModel::onToggleEnabled,
        onOpenMethodsInfo = onOpenMethodsInfo,
        onOpenAccessibilitySettings = viewModel::onOpenAccessibilitySettings,
        onOpenOverlaySettings = viewModel::onOpenOverlaySettings,
        onOpenAppDetailsSettings = viewModel::onOpenAppDetailsSettings
    )
}