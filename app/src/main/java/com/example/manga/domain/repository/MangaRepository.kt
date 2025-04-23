package com.example.manga.domain.repository

import com.example.manga.domain.model.Manga


interface MangaRepository {
//    suspend fun getManga(page: Int): List<Manga>
    suspend fun getMangaPage(page: Int): List<Manga>
}
