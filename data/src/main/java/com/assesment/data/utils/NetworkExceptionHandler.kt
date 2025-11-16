package com.assesment.data.utils

import com.assesment.domain.model.ErrorResponse
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import org.json.JSONException
import retrofit2.HttpException
import java.io.IOException
import java.net.HttpURLConnection
import java.net.SocketTimeoutException


object NetworkExceptionHandler {

    private val gson = Gson()
    fun createFromThrowable(exception: Throwable): UseCaseException { return when (exception) {
            // Handle HTTP-specific errors
            is HttpException -> handleHttpException(exception)

            // Handle network-level errors
            is SocketTimeoutException, is IOException -> UseCaseException.NetworkError(exception)

            // Handle data parsing errors
            is JsonSyntaxException, is JSONException -> UseCaseException.ParsingError(exception)

            // Handle any other unexpected errors
            else -> UseCaseException.UnKnownException(exception)
        }
    }


    private fun handleHttpException(exception: HttpException): UseCaseException {
        val errorResponse = parseErrorResponse(exception)

        return when (exception.code()) {
            // 401 Unauthorized, 403 Forbidden
            HttpURLConnection.HTTP_UNAUTHORIZED,
            HttpURLConnection.HTTP_FORBIDDEN -> {
                UseCaseException.AccessDeniedException(exception, errorResponse)
            }

            // 404 Not Found
            HttpURLConnection.HTTP_NOT_FOUND -> {
                UseCaseException.NotFoundException(exception)
            }

            // 408 Request Timeout
            HttpURLConnection.HTTP_CLIENT_TIMEOUT -> {
                UseCaseException.NetworkError(exception)
            }

            // Other HTTP errors (4xx, 5xx)
            else -> {
                UseCaseException.ResponseException(exception, errorResponse)
            }
        }
    }

    /**
     * Safely parses the error body of an [HttpException] into an [ErrorResponse].
     * @return An [ErrorResponse] if parsing is successful, otherwise null.
     */
    private fun parseErrorResponse(exception: HttpException): ErrorResponse? {
        return try {
            val errorBodyString = exception.response()?.errorBody()?.string()
            gson.fromJson(errorBodyString, ErrorResponse::class.java)
        } catch (e: Exception) {
            // Catches JsonSyntaxException, IOException, etc.
            null
        }
    }
}