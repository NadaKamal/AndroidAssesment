package com.assesment.data.utils

import com.assesment.domain.model.ErrorResponse
import retrofit2.HttpException

sealed class UseCaseException(cause: Throwable) : Throwable(cause) {
    class NetworkError(cause: Throwable) : UseCaseException(cause)
    
    class NotFoundException(cause: HttpException) : UseCaseException(cause)
    
    class AccessDeniedException(
        cause: HttpException,
        val errorResponse: ErrorResponse?
    ) : UseCaseException(cause)
    
    class ResponseException(
        cause: HttpException,
        val errorResponse: ErrorResponse?
    ) : UseCaseException(cause)
    
    class ParsingError(cause: Throwable) : UseCaseException(cause)
    
    class UnKnownException(cause: Throwable) : UseCaseException(cause)
}
