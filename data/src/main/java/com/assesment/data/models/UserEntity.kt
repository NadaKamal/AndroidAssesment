package com.assesment.data.models

import com.google.gson.annotations.SerializedName

data class UserEntity(
    val id: Long,
    val login: String,
    @SerializedName("avatar_url")
    val avatarUrl: String,
    val name: String?,
    val email: String?
)