package com.assesment.data.dataSource.remote

import com.assesment.data.models.AccessTokenResponse
import com.assesment.data.models.DeviceCodeResponse
import com.assesment.data.models.UserEntity
import kotlinx.coroutines.flow.Flow

interface UserRemoteDataSource {
    suspend fun getUser(): Flow<UserEntity>
    suspend fun getDeviceCode(clientId: String, scope: String): Flow<DeviceCodeResponse>
    suspend fun getAccessToken(clientId: String, deviceCode: String): Flow<AccessTokenResponse>
}