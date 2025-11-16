package com.assesment.data.mapper

import com.assesment.data.models.UserEntity
import com.assesment.domain.model.User

fun UserEntity.toDomain(): User = User(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    name = name,
    email = email
)