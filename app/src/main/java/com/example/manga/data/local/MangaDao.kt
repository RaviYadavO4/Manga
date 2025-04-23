package com.example.manga.data.local


import androidx.room.*
import com.example.manga.data.local.entity.MangaEntity

@Dao
interface MangaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(manga: List<MangaEntity>)

    @Query("SELECT * FROM manga")
    suspend fun getAllManga(): List<MangaEntity>

    @Query("DELETE FROM manga")
    suspend fun clearAll()
}
