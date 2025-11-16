package com.assesment.data.models

import com.google.gson.annotations.SerializedName

data class RepositoryEntity(
    val id: Long,
    val name: String,
    val private: Boolean,
    @SerializedName("stargazers_count") val stars: Int,
    @SerializedName("updated_at") val lastUpdated: String,
    val owner: UserEntity
)