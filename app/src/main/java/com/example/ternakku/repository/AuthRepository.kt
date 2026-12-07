package com.devano.ternaku.data.repository

import com.devano.ternaku.data.Resource
import com.devano.ternaku.data.local.TokenManager
import com.devano.ternaku.data.model.*
import com.devano.ternaku.data.remote.ApiService
import com.devano.ternaku.data.safeCall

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