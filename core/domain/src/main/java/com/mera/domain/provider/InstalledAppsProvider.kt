package com.mera.domain.provider

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import com.mera.model.AppConfig
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class InstalledAppsProvider @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val excludedPackages = setOf(
        context.packageName,
        "com.android.systemui",
        "com.android.launcher",
        "com.android.launcher3",
        "com.google.android.apps.nexuslauncher"
    )

    suspend fun loadLaunchableApps(): List<AppConfig> = withContext(Dispatchers.IO) {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)

        val resolveInfos = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            pm.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L))
        } else {
            @Suppress("DEPRECATION")
            pm.queryIntentActivities(intent, 0)
        }

        resolveInfos
            .mapNotNull { info ->
                val pkg = info.activityInfo?.packageName ?: return@mapNotNull null
                if (pkg in excludedPackages) return@mapNotNull null
                val label = info.loadLabel(pm).toString().trim().ifEmpty { pkg }
                AppConfig(
                    packageName = pkg,
                    appName = label,
                    isSelected = false
                )
            }
            .distinctBy { it.packageName }
            .sortedBy { it.appName.lowercase() }
    }
}