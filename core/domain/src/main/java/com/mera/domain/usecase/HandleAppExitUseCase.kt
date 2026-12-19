package com.mera.domain.usecase

import com.mera.database.repository.SessionManagerRepository
import javax.inject.Inject

class HandleAppExitUseCase @Inject constructor(
    private val sessionManagerRepository: SessionManagerRepository
) {
    suspend operator fun invoke() {
        sessionManagerRepository.endActiveSession()
    }
}