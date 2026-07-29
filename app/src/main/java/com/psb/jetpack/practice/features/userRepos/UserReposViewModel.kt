package com.psb.jetpack.practice.features.userRepos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.psb.jetpack.practice.data.model.RepositoryResponseModel
import com.psb.jetpack.practice.data.network.Resource
import com.psb.jetpack.practice.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.annotation.KoinViewModel

@KoinViewModel
class UserReposViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _repositoryResponseModel: MutableStateFlow<Resource<RepositoryResponseModel>> =
        MutableStateFlow(Resource.loading())
    val repositoryResponseModel: StateFlow<Resource<RepositoryResponseModel>> =
        _repositoryResponseModel.asStateFlow()

    fun getUserRepos(user: String) {
        viewModelScope.launch {
            _repositoryResponseModel.value = Resource.loading()
            _repositoryResponseModel.value = userRepository.getUserRepos(user)
        }
    }
}