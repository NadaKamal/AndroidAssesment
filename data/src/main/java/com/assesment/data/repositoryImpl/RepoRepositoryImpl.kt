package com.assesment.data.repositoryImpl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.assesment.data.dataSource.paging.RepositoriesPagingSource
import com.assesment.data.dataSource.remote.RepositoriesRemoteDataSource
import com.assesment.domain.model.RepoBranch
import com.assesment.domain.model.UserRepo
import com.assesment.domain.repository.RepoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RepoRepositoryImpl(
    private val remoteDataSource: RepositoriesRemoteDataSource
) : RepoRepository {
    override fun getUserReposPaging(): Flow<PagingData<UserRepo>> {
        return Pager(config = PagingConfig(pageSize = 10, prefetchDistance = 2), pagingSourceFactory = {
            RepositoriesPagingSource(remoteDataSource)
        }).flow
    }


    override suspend fun getRepoBranches(
        owner: String, repo: String
    ): Flow<List<RepoBranch>> {
        return remoteDataSource.getRepoBranches(owner, repo).map { branchEntities ->
            branchEntities.map { branch ->
                RepoBranch(
                    name = branch.name,
                    commitSha = branch.commit.sha,
                    commitUrl = branch.commit.url,
                    isProtected = branch.isProtected
                )
            }
        }

    }
}