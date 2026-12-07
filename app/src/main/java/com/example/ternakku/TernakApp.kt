package com.example.ternakku

import android.app.Application
import com.example.ternakku.data.local.TokenManager
import com.example.ternakku.data.remote.ApiService
import com.example.ternakku.data.remote.RetrofitClient

class TernakApp : Application() {

    lateinit var tokenManager: TokenManager
        private set
    lateinit var api: ApiService
        private set

    override fun onCreate() {
        super.onCreate()
        tokenManager = TokenManager(this)
        api = RetrofitClient.create(tokenManager)
    }
}