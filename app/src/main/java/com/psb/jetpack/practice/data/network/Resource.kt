package com.psb.jetpack.practice.data.network

sealed interface Resource<out ResponseModel> {
    data object Loading : Resource<Nothing>
    data class Success<ResponseModel>(val data: ResponseModel) : Resource<ResponseModel>
    data class Error(val message: String, val cause: Throwable? = null) : Resource<Nothing>
}