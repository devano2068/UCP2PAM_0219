package com.example.ternakku.data.repository

import com.example.ternakku.data.Resource
import com.example.ternakku.data.local.TokenManager
import com.example.ternakku.data.model.*
import com.example.ternakku.data.remote.ApiService
import com.example.ternakku.data.safeCall

class AuthRepository(
    private val api: ApiService,
    private val tokenManager: TokenManager
) {
    suspend fun login(email: String, password: String): Resource<LoginResponse> {
        val result = safeCall { api.login(LoginRequest(email, password)) }
        if (result is Resource.Success) tokenManager.saveToken(result.data.token)
        return result
    }

    suspend fun register(username: String, email: String, password: String) =
        safeCall { api.register(RegisterRequest(username, email, password)) }

    fun isLoggedIn(): Boolean = tokenManager.getToken() != null

    fun logout() = tokenManager.clear()
}