package com.assesment.data.dataSource.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.assesment.data.dataSource.remote.RepositoriesRemoteDataSource
import com.assesment.data.mapper.toDomain
import com.assesment.domain.model.UserRepo

class RepositoriesPagingSource(
    private val repositoriesRemoteDataSource: RepositoriesRemoteDataSource,
) : PagingSource<Int, UserRepo>() {
    override fun getRefreshKey(state: PagingState<Int, UserRepo>): Int? {
        return state.anchorPosition?.let { anchor ->
            val page = state.closestPageToPosition(anchor)
            page?.prevKey?.plus(1) ?: page?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UserRepo> {
        return try {
            val page = params.key ?: 1
            val perPage = params.loadSize

            val reposData = repositoriesRemoteDataSource.getUserRepos(
                page = page,
                perPage = perPage
            )

            val repos = reposData.map { it.toDomain() }

            LoadResult.Page(
                data = repos,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (repos.isEmpty()) null else page + 1
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
