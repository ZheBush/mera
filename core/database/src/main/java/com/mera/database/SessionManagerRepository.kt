package com.mera.database

import com.mera.model.AppSession

interface SessionManagerRepository {
    suspend fun startActiveSession(packageName: String)
    suspend fun endActiveSession()
    suspend fun getActiveSession(): AppSession?
}