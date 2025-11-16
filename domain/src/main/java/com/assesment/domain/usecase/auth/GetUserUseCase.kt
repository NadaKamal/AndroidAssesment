package com.assesment.domain.usecase.auth

import com.assesment.domain.model.User
import com.assesment.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class GetUserUseCase(private val repository: AuthRepository) {
    suspend fun execute(): Flow<User> {
        return repository.getUser()
    }
}