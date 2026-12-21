package com.feature.apps.impl

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.feature.apps.api.AppsUiState
import com.mera.database.repository.AppConfigRepository
import com.mera.domain.provider.InstalledAppsProvider
import com.mera.model.AppConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject

@HiltViewModel
class AppsViewModel @Inject constructor(
    private val installedAppsProvider: InstalledAppsProvider,
    private val appConfigRepository: AppConfigRepository
) : ViewModel() {

    private val query = MutableStateFlow("")
    private val onlySelected = MutableStateFlow(false)
    private val installedApps = MutableStateFlow<List<AppConfig>>(emptyList())
    private val isLoading = MutableStateFlow(true)
    private val toggleMutex = Mutex()

    init {
        viewModelScope.launch {
            installedApps.value = runCatching {
                installedAppsProvider.loadInstalledTargetApps()
            }.getOrDefault(emptyList())
            isLoading.value = false
        }
    }

    val uiState: StateFlow<AppsUiState> = combine(
        installedApps,
        appConfigRepository.observeAllApps(),
        query,
        onlySelected,
        isLoading
    ) { installed, savedConfigs, search, selectedOnly, loading ->
        val savedByPkg = savedConfigs.associateBy { it.packageName }

        val merged = installed.map { item ->
            val saved = savedByPkg[item.packageName]
            AppConfig(
                packageName = item.packageName,
                appName = saved?.appName?.ifBlank { item.appName } ?: item.appName,
                isSelected = saved?.isSelected ?: false
            )
        }

        val filtered = merged.filter { item ->
            val matchesQuery = search.isBlank() ||
                    item.appName.contains(search, ignoreCase = true) ||
                    item.packageName.contains(search, ignoreCase = true)
            val matchesFilter = !selectedOnly || item.isSelected
            matchesQuery && matchesFilter
        }

        AppsUiState(
            isLoading = loading,
            query = search,
            onlySelected = selectedOnly,
            apps = filtered
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppsUiState()
    )

    fun onQueryChange(value: String) {
        query.value = value
    }

    fun onToggleOnlySelected() {
        onlySelected.value = !onlySelected.value
    }

    fun onToggleApp(item: AppConfig, checked: Boolean) {
        viewModelScope.launch {
            toggleMutex.withLock {
                appConfigRepository.upsertAppConfig(
                    AppConfig(
                        packageName = item.packageName,
                        appName = item.appName,
                        isSelected = checked
                    )
                )
            }
        }
    }
}