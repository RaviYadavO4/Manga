package com.example.manga.data.repository

import com.example.manga.data.local.UserDao
import com.example.manga.data.mapper.toDomain
import com.example.manga.data.mapper.toEntity
import com.example.manga.domain.model.User
import com.example.manga.domain.repository.AuthRepository


class AuthRepositoryImpl(
    private val userDao: UserDao
) : AuthRepository {
    override suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)?.toDomain()
    }

    override suspend fun insertUser(user: User) {
        userDao.insertUser(user.toEntity())
    }
}
