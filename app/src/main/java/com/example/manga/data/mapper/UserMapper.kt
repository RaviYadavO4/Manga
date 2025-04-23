package com.example.manga.data.mapper

import com.example.manga.data.local.entity.UserEntity
import com.example.manga.domain.model.User


fun UserEntity.toDomain(): User = User(email, password)
fun User.toEntity(): UserEntity = UserEntity(email, password)
