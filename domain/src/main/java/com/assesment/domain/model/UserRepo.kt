package com.assesment.domain.model

data class UserRepo (
    val id: Long,
    val name: String,
    val isPrivate: Boolean,
    val stars: Int,
    val lastUpdated: String,
    val owner: User
)