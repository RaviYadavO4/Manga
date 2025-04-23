package com.example.manga.domain.repository

import com.example.manga.domain.model.User


interface AuthRepository {
    suspend fun getUserByEmail(email: String): User?
    suspend fun insertUser(user: User)
}
