package com.psb.jetpack.practice.di

import com.psb.jetpack.practice.data.network.APIService
import com.psb.jetpack.practice.data.network.RetrofitFactory
import com.psb.jetpack.practice.data.repository.UserRepository
import com.psb.jetpack.practice.features.userRepos.UserReposViewModel
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single
import org.koin.plugin.module.dsl.viewModel

object DiModules {
    val apiModule = module {
        single(createdAtStart = true) { RetrofitFactory().createRetrofit().create(APIService::class.java) }
    }
    val repositoryModule = module {
        single<UserRepository>() bind UserRepository::class
    }
    val viewModelModule = module {
        viewModel<UserReposViewModel>()
    }
}