package com.example.manga.di



import com.example.manga.data.repository.AuthRepositoryImpl
import com.example.manga.data.repository.MangaRepositoryImpl
import com.example.manga.domain.repository.AuthRepository
import com.example.manga.domain.repository.MangaRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    single<MangaRepository> { MangaRepositoryImpl(get(), get()) }

}
