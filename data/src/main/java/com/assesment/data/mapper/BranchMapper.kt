package com.assesment.data.mapper

import com.assesment.data.models.RepoBranchEntity
import com.assesment.domain.model.RepoBranch

fun RepoBranchEntity.toDomain(): RepoBranch = RepoBranch(
    name = name,
    commitSha = commit.sha,
    commitUrl = commit.url,
    isProtected = isProtected
)