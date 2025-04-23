package com.example.manga.di


import com.example.manga.presentation.auth.AuthViewModel
import com.example.manga.presentation.face.FaceDetectionViewModel
import com.example.manga.presentation.manga.MangaViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { AuthViewModel(get(),get()) }
    viewModel { MangaViewModel(get()) }
    viewModel { FaceDetectionViewModel() }
}
