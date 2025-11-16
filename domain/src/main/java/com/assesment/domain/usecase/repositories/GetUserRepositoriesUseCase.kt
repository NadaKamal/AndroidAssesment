package com.assesment.domain.usecase.repositories

import com.assesment.domain.repository.RepoRepository

class GetUserRepositoriesUseCase (private val repository: RepoRepository) {
    operator fun invoke() = repository.getUserReposPaging()
}