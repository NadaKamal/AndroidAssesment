package com.assesment.data.dataStore

import com.assesment.data.enums.DataStoreKey
import kotlinx.coroutines.flow.Flow

interface DataStoreRepository {

    suspend fun putString(key: String, value: String)
    suspend fun putInt(key: String, value: Int)
    fun getString(key: DataStoreKey): Flow<String>

    fun getInt(key: DataStoreKey): Flow<Int>

    suspend fun clearAll()
}