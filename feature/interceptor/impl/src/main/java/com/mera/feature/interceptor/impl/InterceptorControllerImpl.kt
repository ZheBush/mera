package com.mera.feature.interceptor.impl

import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.provider.Settings
import android.util.Log
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.ui.platform.ComposeView
import androidx.core.content.ContextCompat
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import com.mera.common.InterceptorPrefs
import com.mera.common.theme.MeraTheme
import com.mera.database.repository.AnalyticsRepository
import com.mera.database.repository.AppConfigRepository
import com.mera.database.repository.MechanicsConfigRepository
import com.mera.domain.controller.InterceptorController
import com.mera.domain.usecase.interceptor.OnInterceptorPassedUseCase
import com.mera.feature.interceptor.InterceptorScreen
import com.mera.feature.interceptor.api.InterceptorState
import com.mera.model.MechanicsConfig
import com.mera.model.analytics.SessionLog
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InterceptorControllerImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val onInterceptorPassedUseCase: OnInterceptorPassedUseCase,
    private val mechanicsConfigRepository: MechanicsConfigRepository,
    private val appConfigRepository: AppConfigRepository,
    private val analyticsRepository: AnalyticsRepository
) : InterceptorController {

    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager

    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        Log.e(TAG, "Error in controllerScope", throwable)
    }

    private val controllerScope = CoroutineScope(
        SupervisorJob() + Dispatchers.Main.immediate + exceptionHandler
    )

    private val overlayState = InterceptorState()
    private var lifecycleOwner: OverlayLifecycleOwner? = null
    private var composeView: ComposeView? = null
    private var isAttached = false
    private var isDismissing = false
    private var showJob: Job? = null

    private val layoutParams = WindowManager.LayoutParams(
        WindowManager.LayoutParams.MATCH_PARENT,
        WindowManager.LayoutParams.MATCH_PARENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_DIM_BEHIND,
        PixelFormat.TRANSLUCENT
    ).apply {
        gravity = Gravity.CENTER
        dimAmount = 0.75f
    }

    @Volatile
    private var currentMechanicsConfig = MechanicsConfig()

    init {
        controllerScope.launch {
            currentMechanicsConfig = mechanicsConfigRepository.observeConfig()
        }
        ContextCompat.getMainExecutor(context).execute {
            warmUp()
        }
    }

    override fun warmUp() {
        if (composeView != null && lifecycleOwner != null) return

        val owner = OverlayLifecycleOwner().apply {
            onCreate()
            onStart()
            onResume()
        }

        val view = ComposeView(context).apply {
            setViewTreeLifecycleOwner(owner)
            setViewTreeSavedStateRegistryOwner(owner)
            setContent {
                MeraTheme {
                    val currentPkg = overlayState.targetPackage
                    val key = overlayState.triggerKey
                    val duration = overlayState.interceptorDuration
                    if (overlayState.isVisible && currentPkg.isNotEmpty()) {
                        InterceptorScreen(
                            appName = currentPkg,
                            triggerKey = key,
                            totalSeconds = duration,
                            onCancelClick = {
                                val todayEpochDay = LocalDate.now().toEpochDay()
                                Log.d("analytics logger", "$todayEpochDay")
                                controllerScope.launch {
                                    val appName = appConfigRepository.getAppConfig(currentPkg)?.appName ?: currentPkg
                                    Log.d("analytics logger", "session log in interceptor controller: ${appName}, ${currentPkg}}")
                                    analyticsRepository.recordSession(
                                        SessionLog(
                                            packageName = currentPkg,
                                            appName = appName,
                                            startedAtEpochMs = System.currentTimeMillis(),
                                            durationMs = 0L,
                                            dayEpochDay = todayEpochDay,
                                            wasCanceledOnInterceptor = true
                                        )
                                    )
                                }
                                dismiss()
                                goHome()
                            },
                            onAllowClick = {
                                InterceptorPrefs.allowOnce(currentPkg)
                                dismiss()
                                controllerScope.launch {
                                    onInterceptorPassedUseCase(currentPkg)
                                }
                            }
                        )
                    }
                }
            }
        }

        lifecycleOwner = owner
        composeView = view
    }

    override fun show(targetPackage: String) {
        if (!Settings.canDrawOverlays(context)) return
        if (targetPackage.isBlank()) return

        warmUp()
        val view = composeView ?: return

        showJob?.cancel()
        showJob = controllerScope.launch {
            val freshConfig = runCatching {
                mechanicsConfigRepository.observeConfig()
            }.getOrElse { error ->
                Log.e(TAG, "Failed to read mechanics config, using cached", error)
                currentMechanicsConfig
            }
            currentMechanicsConfig = freshConfig

            if (isDismissing) return@launch

            overlayState.targetPackage = targetPackage
            overlayState.interceptorDuration = freshConfig.interceptorDuration.coerceIn(3, 60)
            overlayState.triggerKey++
            overlayState.isVisible = true

            if (!isAttached) {
                runCatching {
                    windowManager.addView(view, layoutParams)
                    isAttached = true
                }.onFailure { error ->
                    Log.e(TAG, "Failed to add overlay view", error)
                    overlayState.isVisible = false
                    isAttached = false
                    isDismissing = false
                }
            }
        }
    }

    override fun dismiss() {
        showJob?.cancel()
        isDismissing = true
        overlayState.isVisible = false

        val view = composeView ?: run {
            isDismissing = false
            return
        }
        if (!isAttached) {
            isDismissing = false
            return
        }

        isAttached = false
        runCatching {
            windowManager.removeViewImmediate(view)
        }.onFailure {
            runCatching { windowManager.removeView(view) }
        }.also {
            isDismissing = false
        }
    }

    private fun goHome() {
        val homeIntent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_HOME)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED
        }
        runCatching {
            context.startActivity(homeIntent)
        }.onFailure { error ->
            Log.e(TAG, "Failed to start home intent", error)
        }
    }

    companion object {
        private const val TAG = "InterceptorController"
    }
}
