package com.mera.accessibility

import android.accessibilityservice.AccessibilityService
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import com.mera.common.InterceptorPrefs
import com.mera.database.repository.AppConfigRepository
import com.mera.database.repository.AppStateRepository
import com.mera.database.repository.MechanicsConfigRepository
import com.mera.domain.controller.InterceptorController
import com.mera.domain.usecase.HandleAppExitUseCase
import com.mera.domain.usecase.HandleAppLaunchUseCase
import com.mera.domain.usecase.grayscale.SetGrayscaleUseCase
import com.mera.domain.usecase.interceptor.DismissInterceptorUseCase
import com.mera.domain.usecase.interceptor.ShowInterceptorUseCase
import com.mera.domain.usecase.timer.StartTimerUseCase
import com.mera.domain.usecase.timer.StopTimerUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import javax.inject.Inject

@AndroidEntryPoint
class AppAccessibilityService : AccessibilityService() {

    @Inject lateinit var appStateRepository: AppStateRepository
    @Inject lateinit var appConfigRepository: AppConfigRepository
    @Inject lateinit var mechanicsConfigRepository: MechanicsConfigRepository
    @Inject lateinit var handleAppLaunchUseCase: HandleAppLaunchUseCase
    @Inject lateinit var handleAppExitUseCase: HandleAppExitUseCase
    @Inject lateinit var showInterceptorUseCase: ShowInterceptorUseCase
    @Inject lateinit var dismissInterceptorUseCase: DismissInterceptorUseCase
    @Inject lateinit var startTimerUseCase: StartTimerUseCase
    @Inject lateinit var stopTimerUseCase: StopTimerUseCase
    @Inject lateinit var setGrayscaleUseCase: SetGrayscaleUseCase
    @Inject lateinit var interceptorController: InterceptorController

    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        Log.e(TAG, "Error in serviceScope", throwable)
    }

    private val serviceScope = CoroutineScope(
        SupervisorJob() + Dispatchers.Default + exceptionHandler
    )

    private val transitionMutex = Mutex()
    private var transitionJob: Job? = null

    private var currentPackage: String? = null
    private var activeInterceptedPackage: String? = null

    private val ignoredPackages = setOf(
        "com.android.systemui",
        "android",
        "com.android.launcher",
        "com.android.launcher3",
        "com.google.android.apps.nexuslauncher",
        "com.google.android.inputmethod.latin",
        "com.google.android.googlequicksearchbox",
        "com.samsung.android.honeyboard",
        "com.google.android.gms"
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
        Log.d("accessibility_pkg", "pkg=$packageName cls=${event.className}")
        val className = event.className?.toString().orEmpty()
        if (className == "android.inputmethodservice.SoftInputWindow" ||
            className.contains("InputMethod", ignoreCase = true)
        ) {
            return
        }

        if (event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return

        val packageName = event.packageName?.toString() ?: return
        if (packageName.isBlank() || packageName == this.packageName || packageName in ignoredPackages) {
            return
        }

        if (packageName == currentPackage) return

        val previousPackage = currentPackage
        currentPackage = packageName
        InterceptorPrefs.clearIfDifferent(packageName)

        transitionJob?.cancel()
        transitionJob = serviceScope.launch {
            transitionMutex.withLock {
                if (previousPackage != null) {
                    Log.d("analytics logger", "stop timer in accessibility service if previous package != null")
                    handleAppExitUseCase()
                    stopTimerUseCase()
                    setGrayscaleUseCase(false)

                    if (activeInterceptedPackage != null && activeInterceptedPackage != packageName) {
                        activeInterceptedPackage = null
                        withContext(Dispatchers.Main.immediate) {
                            dismissInterceptorUseCase()
                        }
                    }
                }

                if (!appStateRepository.getIsEnabled()) return@withLock

                val appConfig = appConfigRepository.getAppConfig(packageName)
                if (appConfig?.isSelected != true) return@withLock

                val mechanics = mechanicsConfigRepository.observeConfig()
                val actions = handleAppLaunchUseCase(packageName) ?: return@withLock

                val willShowInterceptor =
                    mechanics.isInterceptorEnabled &&
                            actions.shouldShowInterceptor &&
                            !InterceptorPrefs.isBypassed(packageName)

                if (willShowInterceptor) {
                    activeInterceptedPackage = packageName
                    withContext(Dispatchers.Main.immediate) {
                        showInterceptorUseCase(packageName)
                    }
                } else if (mechanics.isGrayscaleEnabled && actions.shouldEnableGrayscale) {
                    setGrayscaleUseCase(true)
                }

                if (mechanics.isTimerEnabled && actions.shouldTimer) {
                    startTimerUseCase(packageName)
                }
            }
        }
    }

    private fun stopActiveControls() {
        activeInterceptedPackage = null
        serviceScope.launch(Dispatchers.Main.immediate) {
            dismissInterceptorUseCase()
            Log.d("analytics logger", "stop timer in accessibility service if stop active controls")
            stopTimerUseCase()
            setGrayscaleUseCase(false)
        }
    }

    override fun onInterrupt() {
        currentPackage = null
        transitionJob?.cancel()
        stopActiveControls()
    }

    override fun onDestroy() {
        currentPackage = null
        activeInterceptedPackage = null
        transitionJob?.cancel()
        serviceScope.cancel()
        super.onDestroy()
    }

    companion object {
        private const val TAG = "AppAccessibilityService"
    }
}
