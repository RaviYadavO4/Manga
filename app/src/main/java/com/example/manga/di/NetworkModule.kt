package com.example.manga.di

import com.example.manga.data.remote.MangaApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import org.koin.dsl.module

val networkModule = module {


    single {
        // Create logging interceptor
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY // Logs request and response body
        }

        // Add interceptor to OkHttpClient
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://mangaverse-api.p.rapidapi.com/")
            .client(get()) // Use the OkHttpClient with logging
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<MangaApiService> {
        get<Retrofit>().create(MangaApiService::class.java)
    }
}
