package com.assesment.domain.repository

import androidx.paging.PagingData
import com.assesment.domain.model.RepoBranch
import com.assesment.domain.model.UserRepo
import kotlinx.coroutines.flow.Flow

interface RepoRepository {
    fun getUserReposPaging(): Flow<PagingData<UserRepo>>
    suspend fun getRepoBranches(owner: String, repo: String): Flow<List<RepoBranch>>
}