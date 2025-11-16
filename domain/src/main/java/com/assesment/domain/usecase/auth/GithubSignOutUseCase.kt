package com.assesment.domain.usecase.auth

import com.assesment.domain.repository.AuthRepository

class GithubSignOutUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.signOut()
}