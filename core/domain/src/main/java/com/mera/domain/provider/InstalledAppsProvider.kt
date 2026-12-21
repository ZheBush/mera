package com.mera.domain.provider

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import com.mera.model.AppConfig
import com.mera.model.TargetApps
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class InstalledAppsProvider @Inject constructor(
    @ApplicationContext private val context: Context
) {

    suspend fun loadInstalledTargetApps(): List<AppConfig> = withContext(Dispatchers.IO) {
        val pm = context.packageManager

        TargetApps.list.mapNotNull { target ->
            val appInfo = try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    pm.getApplicationInfo(
                        target.packageName,
                        PackageManager.ApplicationInfoFlags.of(0L)
                    )
                } else {
                    @Suppress("DEPRECATION")
                    pm.getApplicationInfo(target.packageName, 0)
                }
            } catch (_: PackageManager.NameNotFoundException) {
                null
            } ?: return@mapNotNull null

            val label = pm.getApplicationLabel(appInfo)
                .toString()
                .trim()
                .ifEmpty { target.appName }

            AppConfig(
                packageName = target.packageName,
                appName = label,
                isSelected = false
            )
        }
    }
}