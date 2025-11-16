package com.assesment.data.models

import com.google.gson.annotations.SerializedName

data class RepoBranchEntity (
    val name: String,
    val commit: CommitInfoEntity,
    @SerializedName("protected") val isProtected: Boolean
)

data class CommitInfoEntity(
    val sha: String,
    val url: String
)