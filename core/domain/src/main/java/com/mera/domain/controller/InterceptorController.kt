package com.mera.domain.controller

interface InterceptorController {
    fun warmUp()
    fun show(targetPackage: String)
    fun dismiss()
}