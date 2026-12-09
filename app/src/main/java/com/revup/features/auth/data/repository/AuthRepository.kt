package com.revup.features.auth.data.repository

import com.revup.features.auth.data.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val user: Flow<Result<User>>
    val token: Flow<String?>
    val name: Flow<String?>

    val email: Flow<String?>
    suspend fun login(email: String, password: String)
    suspend fun register(email: String, name: String,apellido1: String,telefono: String, password: String)
    suspend fun logout()
}
