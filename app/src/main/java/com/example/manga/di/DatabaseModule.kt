package com.example.manga.di


import android.app.Application
import androidx.room.Room
import com.example.manga.data.local.AppDatabase
import com.example.manga.data.local.UserDao
import org.koin.dsl.module

val databaseModule = module {
    single {
        Room.databaseBuilder(get<Application>(), AppDatabase::class.java, "app_database")
            .fallbackToDestructiveMigration()
            .build()
    }

    single<UserDao> { get<AppDatabase>().userDao() }
    single { get<AppDatabase>().mangaDao() }

}
