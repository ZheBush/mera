package com.mera.domain.controller

interface InterceptorController {
    fun show(targetPackage: String)
    fun dismiss()
}