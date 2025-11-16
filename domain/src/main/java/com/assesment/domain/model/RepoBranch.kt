package com.assesment.domain.model


data class RepoBranch(   val name: String,
                         val commitSha: String,
                         val commitUrl: String,
                         val isProtected: Boolean
)