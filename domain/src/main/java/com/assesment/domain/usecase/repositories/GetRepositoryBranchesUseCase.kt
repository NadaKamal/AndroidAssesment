package com.assesment.domain.usecase.repositories

import androidx.paging.PagingData
import com.assesment.domain.model.UserRepo
import com.assesment.domain.repository.RepoRepository
import kotlinx.coroutines.flow.Flow

class GetRepositoryBranchesUseCase (private val repository: RepoRepository) {
    fun execute(): Flow<PagingData<UserRepo>> {
        return repository.getUserReposPaging()
    }
}