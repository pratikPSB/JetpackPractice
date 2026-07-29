package com.psb.jetpack.practice.data.network

import com.psb.jetpack.practice.data.model.RepositoryResponseModel
import org.koin.core.annotation.Singleton
import retrofit2.http.GET
import retrofit2.http.Path

@Singleton
interface APIService {

    @GET("users/{user}/repos")
    suspend fun listRepos(@Path("user") user: String?): RepositoryResponseModel
}