package com.example.manga.data.mapper

import com.example.manga.data.local.entity.MangaEntity
import com.example.manga.data.remote.dto.MangaDto
import com.example.manga.domain.model.Manga


fun MangaEntity.toDomain(): Manga = Manga(id, title, image, description)
fun Manga.toEntity(): MangaEntity = MangaEntity(id, title, image, description)

fun MangaDto.toDomain(): Manga {
    return Manga(
        id = id,
        title = title.trim(),
        image = thumb,
        description = summary.trim()
    )

}
