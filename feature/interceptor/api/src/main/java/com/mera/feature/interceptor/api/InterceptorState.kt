package com.mera.feature.interceptor.api

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class InterceptorState{
    var isVisible by mutableStateOf(false)
    var targetPackage by mutableStateOf("")
    var appName by mutableStateOf("")
    var triggerKey by mutableIntStateOf(0)
    var interceptorDuration by mutableIntStateOf(10)
}
