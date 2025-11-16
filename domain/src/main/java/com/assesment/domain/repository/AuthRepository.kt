package com.assesment.domain.repository

import com.assesment.domain.model.DeviceCode
import com.assesment.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun getUser(): Flow<User>

    suspend fun startDeviceAuth(): Flow<DeviceCode>
    suspend fun pollAccessToken(deviceCode: String): Flow<String?>
    suspend fun saveAccessToken(token: String)
    fun getAccessToken(): Flow<String?>
    suspend fun signOut()
}