package com.mera.accessibility

import android.accessibilityservice.AccessibilityService
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import com.mera.common.InterceptorPrefs
import com.mera.database.AppStateRepository
import com.mera.domain.controller.InterceptorController
import com.mera.domain.usecase.HandleAppExitUseCase
import com.mera.domain.usecase.HandleAppLaunchUseCase
import com.mera.domain.usecase.grayscale.SetGrayscaleUseCase
import com.mera.domain.usecase.interceptor.DismissInterceptorUseCase
import com.mera.domain.usecase.interceptor.ShowInterceptorUseCase
import com.mera.domain.usecase.timer.StartTimerUseCase
import com.mera.domain.usecase.timer.StopTimerUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@AndroidEntryPoint
class AppAccessibilityService : AccessibilityService() {

    @Inject lateinit var appStateRepository: AppStateRepository
    @Inject lateinit var handleAppLaunchUseCase: HandleAppLaunchUseCase
    @Inject lateinit var handleAppExitUseCase: HandleAppExitUseCase
    @Inject lateinit var showInterceptorUseCase: ShowInterceptorUseCase
    @Inject lateinit var dismissInterceptorUseCase: DismissInterceptorUseCase
    @Inject lateinit var startTimerUseCase: StartTimerUseCase
    @Inject lateinit var stopTimerUseCase: StopTimerUseCase
    @Inject lateinit var setGrayscaleUseCase: SetGrayscaleUseCase
    @Inject lateinit var interceptorController: InterceptorController

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var currentPackage: String? = null
    private var activeInterceptedPackage: String? = null

    private val ignoredPackages = setOf(
        "com.android.systemui",
        "android",
        "com.android.launcher",
        "com.android.launcher3",
        "com.google.android.apps.nexuslauncher"
    )

    override fun onServiceConnected() {
        super.onServiceConnected()

        serviceScope.launch(Dispatchers.Main.immediate) {
            interceptorController.warmUp()
        }

        serviceScope.launch {
            appStateRepository.observeIsEnabled()
                .distinctUntilChanged()
                .collect { isEnabled ->
                    if (!isEnabled) {
                        stopActiveControls()
                    }
                }
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        if (event.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            val packageName = event.packageName?.toString() ?: return

            if (packageName == this.packageName || packageName in ignoredPackages) return

            if (packageName != currentPackage) {
                val previousPackage = currentPackage
                currentPackage = packageName

                if (previousPackage != null) {
                    serviceScope.launch {
                        handleAppExitUseCase()
                        stopTimerUseCase()
                        setGrayscaleUseCase(false)
                        if (activeInterceptedPackage != null && activeInterceptedPackage != packageName) {
                            activeInterceptedPackage = null
                            withContext(Dispatchers.Main) {
                                dismissInterceptorUseCase()
                            }
                        }
                    }
                    InterceptorPrefs.clearIfDifferent(packageName)
                }

                serviceScope.launch {
                    if (!appStateRepository.getIsEnabled()) return@launch

                    val actions = handleAppLaunchUseCase(packageName)
                    if (actions != null) {
                        val willShowInterceptor = actions.shouldShowInterceptor && !InterceptorPrefs.isBypassed(packageName)
                        if (willShowInterceptor) {
                            activeInterceptedPackage = packageName
                            withContext(Dispatchers.Main) {
                                showInterceptorUseCase(packageName)
                            }
                        } else if (actions.shouldEnableGrayscale) {
                            setGrayscaleUseCase(true)
                        }
                        if (actions.shouldTimer) {
                            startTimerUseCase(packageName)
                        }
                    }
                }
            }
        }
    }

    private fun stopActiveControls() {
        activeInterceptedPackage = null
        serviceScope.launch(Dispatchers.Main) {
            dismissInterceptorUseCase()
            stopTimerUseCase()
            setGrayscaleUseCase(false)
        }
    }

    override fun onInterrupt() {
        currentPackage = null
        stopActiveControls()
    }

    override fun onDestroy() {
        stopActiveControls()
        serviceScope.cancel()
        super.onDestroy()
    }
}