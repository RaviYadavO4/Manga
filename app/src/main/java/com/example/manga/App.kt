package com.example.manga

import android.app.Application
import com.example.manga.di.appModule
import com.example.manga.di.databaseModule
import com.example.manga.di.networkModule
import com.example.manga.di.repositoryModule
import com.example.manga.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(
                appModule,
                databaseModule,
                repositoryModule,
                viewModelModule,
                networkModule
            )
        }
    }
}
