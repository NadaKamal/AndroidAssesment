package com.assesment.domain.usecase.auth

import com.assesment.domain.model.DeviceCode
import com.assesment.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class GithubSignInUseCase (private val repository: AuthRepository) {

    suspend fun execute(): Flow<DeviceCode> {
       return repository.startDeviceAuth()
    }
}

