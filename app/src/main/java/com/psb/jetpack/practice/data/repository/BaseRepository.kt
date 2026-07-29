package com.psb.jetpack.practice.data.repository

import com.psb.jetpack.practice.data.network.ApiErrorParser
import com.psb.jetpack.practice.data.network.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext

abstract class BaseRepository {
    private var currentJob: Job? = null

    protected suspend fun <T> safeApiCall(apiCall: suspend () -> T): Resource<T> {
        // Cancel any active job before starting a new one
        currentJob?.cancel()

        return withContext(Dispatchers.IO) {
            currentJob = coroutineContext[Job.Key] // Track the current coroutine's job

            try {
                if (!coroutineContext.isActive) {
                    return@withContext Resource.Error("Request cancelled")
                }
                Resource.Success(apiCall.invoke())
            } catch (throwable: Throwable) {
                val errorMessage = ApiErrorParser.parseError(throwable)
                Resource.Error(errorMessage)
            }
        }

    }
}