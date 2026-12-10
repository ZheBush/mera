package com.mera.domain.controller

interface TimerController {
    fun start(targetPackage: String)
    fun stop()
}