package com.mera.database

import android.content.Context
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.util.LruCache
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object AppIconLoader {

    private const val MAX_CACHE_ENTRIES = 32

    private val cache = object : LruCache<String, Drawable>(MAX_CACHE_ENTRIES) {}

    suspend fun getAppIcon(context: Context, packageName: String): Drawable? {
        cache.get(packageName)?.let { return it }

        return withContext(Dispatchers.IO) {
            cache.get(packageName)?.let { return@withContext it }

            val drawable = try {
                context.packageManager.getApplicationIcon(packageName)
            } catch (_: PackageManager.NameNotFoundException) {
                null
            }

            if (drawable != null) {
                cache.put(packageName, drawable)
            }
            drawable
        }
    }
}