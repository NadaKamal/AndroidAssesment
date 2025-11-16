package com.assesment.data.repositoryImpl

import com.assesment.data.dataSource.remote.UserRemoteDataSource
import com.assesment.data.dataStore.DataStoreRepository
import com.assesment.data.enums.DataStoreKey
import com.assesment.data.mapper.toDomain
import com.assesment.data.utils.NetworkExceptionHandler
import com.assesment.domain.model.DeviceCode
import com.assesment.domain.model.User
import com.assesment.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach

class AuthRepositoryImpl(private val remoteDataSource: UserRemoteDataSource,
                         private val dataStoreRepository: DataStoreRepository,
                         private val clientId: String,
                         private val scope: String): AuthRepository {
    override suspend fun startDeviceAuth(): Flow<DeviceCode> =
         remoteDataSource.getDeviceCode(clientId, scope).map {
            DeviceCode(
                it.deviceCode,
                it.userCode,
                it.verificationUri,
                it.expiresIn,
                it.interval
            )
        }.catch {
             NetworkExceptionHandler.createFromThrowable(it)
         }


    override suspend fun getUser(): Flow<User> {
        return remoteDataSource.getUser().map { it.toDomain() }
    }

    override suspend fun pollAccessToken(deviceCode: String): Flow<String?> = remoteDataSource.getAccessToken(clientId, deviceCode)
        .onEach {
            it.accessToken?.let { saveAccessToken(it) }
        }
        .map {
            it.accessToken
        }.catch {
        NetworkExceptionHandler.createFromThrowable(it)
    }

    override suspend fun saveAccessToken(token: String) {
        dataStoreRepository.putString(DataStoreKey.AuthToken.key,token)
    }

    override fun getAccessToken(): Flow<String?> {
      return  dataStoreRepository.getString(DataStoreKey.AuthToken)
    }

    override suspend fun signOut() {
        dataStoreRepository.clearAll()
    }
}
