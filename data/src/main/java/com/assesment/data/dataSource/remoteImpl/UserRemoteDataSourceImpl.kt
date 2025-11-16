package com.assesment.data.dataSource.remoteImpl

import com.assesment.data.dataSource.remote.UserRemoteDataSource
import com.assesment.data.models.AccessTokenResponse
import com.assesment.data.models.DeviceCodeResponse
import com.assesment.data.models.UserEntity
import com.assesment.data.network.service.ApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserRemoteDataSourceImpl(
    private val apiService: ApiService
) : UserRemoteDataSource {
    override suspend fun getUser(): Flow<UserEntity> = flow {
        emit(apiService.getUser())
    }


    override suspend fun getDeviceCode(
        clientId: String,
        scope: String
    ): Flow<DeviceCodeResponse> = flow {
        emit(apiService.getDeviceCode(clientId, scope))
    }


    override suspend fun getAccessToken(
        clientId: String,
        deviceCode: String
    ): Flow<AccessTokenResponse>  = flow {
        emit(apiService.getAccessToken(clientId,deviceCode))
    }


}