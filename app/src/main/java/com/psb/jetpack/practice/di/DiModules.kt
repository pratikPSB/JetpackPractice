package com.psb.jetpack.practice.di

import com.psb.jetpack.practice.BuildConfig
import com.psb.jetpack.practice.data.network.APIService
import com.psb.jetpack.practice.data.repository.UserRepository
import com.psb.jetpack.practice.features.userRepos.UserReposViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single
import org.koin.plugin.module.dsl.viewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object DiModules {
    val networkModule = module {
        single {
            HttpLoggingInterceptor().apply {
                level =
                    if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY else HttpLoggingInterceptor.Level.NONE
            }
        }
        single {
            OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .callTimeout(60, TimeUnit.SECONDS)
                .addInterceptor(get<HttpLoggingInterceptor>())
                .build()
        }
        single {
            Retrofit.Builder()
                .baseUrl("https://api.github.com")
                .client(get<OkHttpClient>())
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }
        single<APIService> { get<Retrofit>().create(APIService::class.java) }
    }
    val repositoryModule = module {
        single<UserRepository>() bind UserRepository::class
    }
    val viewModelModule = module {
        viewModel<UserReposViewModel>()
    }
}