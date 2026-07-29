package com.psb.jetpack.practice

import android.app.Application
import com.psb.jetpack.practice.di.DiModules
import org.koin.android.ext.koin.androidLogger
import org.koin.core.annotation.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

@KoinApplication
class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(level = if (BuildConfig.DEBUG) Level.DEBUG else Level.ERROR)
            modules(DiModules.networkModule, DiModules.repositoryModule, DiModules.viewModelModule)
        }
    }
}