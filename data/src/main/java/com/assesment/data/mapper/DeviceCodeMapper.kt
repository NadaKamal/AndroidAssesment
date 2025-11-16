package com.assesment.data.mapper

import com.assesment.data.models.DeviceCodeResponse
import com.assesment.domain.model.DeviceCode

fun DeviceCodeResponse.toDomain(): DeviceCode {
    return DeviceCode(
        deviceCode = deviceCode,
        userCode = userCode,
        verificationUri = verificationUri,
        expiresIn = expiresIn,
        interval = interval
    )
}