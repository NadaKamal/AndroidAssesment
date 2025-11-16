package com.assesment.domain.usecase.auth

import com.assesment.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class PollAccessTokenUseCase(private val repository: AuthRepository) {

    suspend fun execute(deviceCode: String): Flow<String?> {
        return repository.pollAccessToken(deviceCode)
    }
}

