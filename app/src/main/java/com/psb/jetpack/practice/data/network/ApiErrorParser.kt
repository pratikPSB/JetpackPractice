package com.psb.jetpack.practice.data.network

import com.google.gson.Gson
import okio.IOException
import retrofit2.HttpException

object ApiErrorParser {
    data class ApiErrorResponse(
        val data: Any?,
        val status: Int,
        val message: String,
        val pagination: Any?,
        val localizeKey: String
    )

    fun parseError(throwable: Throwable): String {
        return when (throwable) {
            is HttpException -> {
                val errorBody = throwable.response()?.errorBody()?.string()
                if (!errorBody.isNullOrEmpty()) {
                    try {
                        val apiError = Gson().fromJson(errorBody, ApiErrorResponse::class.java)
                        apiError.message // Return the error message from the response
                    } catch (e: Exception) {
                        "Unexpected error: Unable to parse error response."
                    }
                } else {
                    "HTTP ${throwable.code()}: ${throwable.message()}"
                }
            }

            is IOException -> {
                "Network error: ${throwable.message}"
            }

            else -> {
                "Unexpected error: ${throwable.localizedMessage ?: throwable.toString()}"
            }
        }
    }
}
