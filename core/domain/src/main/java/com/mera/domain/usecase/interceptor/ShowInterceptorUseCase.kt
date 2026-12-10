package com.mera.domain.usecase.interceptor

import com.mera.domain.controller.InterceptorController
import javax.inject.Inject

class ShowInterceptorUseCase @Inject constructor(
    private val interceptorController: InterceptorController
) {
    operator fun invoke(targetPackage: String) {
        interceptorController.show(targetPackage)
    }
}