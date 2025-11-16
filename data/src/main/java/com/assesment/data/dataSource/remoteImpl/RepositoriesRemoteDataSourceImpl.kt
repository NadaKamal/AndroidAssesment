package com.assesment.data.dataSource.remoteImpl

import com.assesment.data.dataSource.remote.RepositoriesRemoteDataSource
import com.assesment.data.models.RepoBranchEntity
import com.assesment.data.models.RepositoryEntity
import com.assesment.data.models.UserEntity
import com.assesment.data.network.service.ApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class RepositoriesRemoteDataSourceImpl(
    val apiService: ApiService
) : RepositoriesRemoteDataSource {
    override suspend fun getUserRepos(
        page: Int,
        perPage: Int
    ): List<RepositoryEntity>  {
        val response = apiService.getUserRepos(page = page, perPage = perPage)
        return response.map { dto ->
            RepositoryEntity(
                id = dto.id,
                name = dto.name,
                private = dto.private,
                stars = dto.stars,
                lastUpdated = dto.lastUpdated,
                owner = UserEntity(
                    id = dto.owner.id,
                    login = dto.owner.login,
                    avatarUrl = dto.owner.avatarUrl,
                    name = dto.name,
                    email = dto.owner.email,

                )
            )
        }

    }


    override suspend fun getRepoBranches(
        owner: String,
        repo: String
    ): Flow<ArrayList<RepoBranchEntity>> = flow {
        emit(apiService.getRepoBranches(owner,repo))
    }

}