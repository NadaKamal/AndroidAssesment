package com.assesment.data.mapper

import com.assesment.data.models.AccessTokenResponse
import com.assesment.domain.model.AccessToken

fun AccessTokenResponse.toDomain(): AccessToken = AccessToken(
    accessToken = accessToken,
    tokenType = tokenType,
    error = error,
    scope = scope
)
