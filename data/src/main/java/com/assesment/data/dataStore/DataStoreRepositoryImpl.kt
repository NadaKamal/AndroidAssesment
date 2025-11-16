package com.assesment.data.dataStore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.assesment.data.enums.DataStoreKey
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.take

class DataStoreRepositoryImpl (
    private val dataStorePreferences:DataStore<Preferences>,
    context: Context
): DataStoreRepository {
    private val gson = Gson()


    override suspend fun putString(key: String, value: String) {
        val preferencesKey = stringPreferencesKey(key)
        dataStorePreferences.edit { preferences ->
            preferences[preferencesKey] = value
        }
    }

    override suspend fun putInt(key: String, value: Int) {
        val preferencesKey = intPreferencesKey(key)

        dataStorePreferences.edit { preferences ->
            preferences[preferencesKey] = value
        }
    }

    override fun getString(key: DataStoreKey): Flow<String> {
        val preferencesKey = stringPreferencesKey(key.key)
        return dataStorePreferences.data.map { preferences ->
            preferences[preferencesKey].orEmpty()
        }.take(1)
    }

    override fun getInt(key: DataStoreKey): Flow<Int> {
        val preferencesKey = intPreferencesKey(key.key)
        return dataStorePreferences.data.map { preferences ->
            preferences[preferencesKey] ?: 0
        }.take(1)
    }


    override suspend fun clearAll() {
        dataStorePreferences.edit { preferences ->
            preferences.asMap().keys
                .forEach { preferences.remove(it) }
        }
    }
}