package com.psb.jetpack.practice.data.repository

import com.psb.jetpack.practice.data.model.RepositoryResponseModel
import com.psb.jetpack.practice.data.network.APIService
import com.psb.jetpack.practice.data.network.Resource

class UserRepository(private val apiService: APIService) : BaseRepository() {
    suspend fun getUserRepos(user: String): Resource<RepositoryResponseModel> {
        return safeApiCall { apiService.listRepos(user = user) }
    }
}