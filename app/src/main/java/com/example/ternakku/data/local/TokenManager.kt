package com.example.ternakku.data.local

import android.content.Context

class TokenManager(context: Context) {

    private val prefs = context.getSharedPreferences("ternaku_prefs", Context.MODE_PRIVATE)

    fun saveToken(token: String) = prefs.edit().putString(KEY_TOKEN, token).apply()

    fun getToken(): String? = prefs.getString(KEY_TOKEN, null)

    fun clear() = prefs.edit().clear().apply()

    companion object {
        private const val KEY_TOKEN = "jwt_token"
    }
}