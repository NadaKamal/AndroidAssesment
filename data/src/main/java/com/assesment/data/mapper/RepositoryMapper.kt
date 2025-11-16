package com.assesment.data.mapper

import com.assesment.data.models.RepositoryEntity
import com.assesment.domain.model.UserRepo

fun RepositoryEntity.toDomain(): UserRepo = UserRepo(
    id = id,
    name = name,
    isPrivate = private,
    stars = stars,
    lastUpdated = lastUpdated,
    owner = owner.toDomain()
)