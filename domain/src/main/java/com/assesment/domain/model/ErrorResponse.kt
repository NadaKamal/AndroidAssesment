package com.assesment.domain.model

import com.google.gson.annotations.SerializedName

data class ErrorResponse(
    @SerializedName("set")
    val `set`: Int?,
    @SerializedName("error_key")
    val errorKey: String? = null,
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("cms_error")
    val cmsError: String? = null,
)