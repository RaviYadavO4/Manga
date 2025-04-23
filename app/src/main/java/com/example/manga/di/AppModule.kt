package com.example.manga.di


import android.content.Context
import android.content.SharedPreferences
import org.koin.dsl.module

val appModule = module {
    single<SharedPreferences> {
        get<Context>().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    }
}
