package com.assesment.data.dataSource.remote

import com.assesment.data.models.RepoBranchEntity
import com.assesment.data.models.RepositoryEntity
import kotlinx.coroutines.flow.Flow

interface RepositoriesRemoteDataSource {
    suspend fun getUserRepos(page: Int, perPage: Int = 30): List<RepositoryEntity>
    suspend fun getRepoBranches(owner: String, repo: String): Flow<List<RepoBranchEntity>>
}