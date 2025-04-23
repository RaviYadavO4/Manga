package com.example.manga.data.repository


import android.util.Log
import com.example.manga.data.local.MangaDao
import com.example.manga.data.mapper.toDomain
import com.example.manga.data.mapper.toEntity
import com.example.manga.data.remote.MangaApiService
import com.example.manga.domain.model.Manga
import com.example.manga.domain.repository.MangaRepository

class MangaRepositoryImpl(
    private val api: MangaApiService,
    private val dao: MangaDao
) : MangaRepository {
    override suspend fun getMangaPage(page: Int): List<Manga> {
        return try {
            val remote = api.fetchManga(page).data.map { it.toDomain() }
            Log.v("fetchManga","--------"+remote)
            if (page == 1) {
                dao.clearAll() // Only clear cache on first page
            }
            dao.insertAll(remote.map { it.toEntity() })
            remote
        } catch (e: Exception) {
            if (page == 1) dao.getAllManga().map { it.toDomain() } else emptyList()
        }
    }

}
