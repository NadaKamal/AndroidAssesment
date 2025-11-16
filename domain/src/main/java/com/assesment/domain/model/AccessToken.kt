package com.assesment.domain.model

data class AccessToken(
    val accessToken: String?,
    val tokenType: String?,
    val scope: String?,
    val error: String? = null
)