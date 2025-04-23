package com.example.manga.data.remote


import com.example.manga.data.remote.dto.MangaApiResponse
import com.example.manga.data.remote.dto.MangaDto
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface MangaApiService {
    @Headers(
        "x-rapidapi-key: 42aefe17d9mshb3060cdfa180034p1ab85ajsn9be1b50db0c0",
        "x-rapidapi-host: mangaverse-api.p.rapidapi.com"
    )
    @GET("manga/fetch")
    suspend fun fetchManga(
        @Query("page") page: Int
    ): MangaApiResponse
}
