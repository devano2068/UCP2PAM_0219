package com.example.ternakku

import android.app.Application
import com.devano.ternaku.data.local.TokenManager
import com.devano.ternaku.data.remote.ApiService
import com.devano.ternaku.data.remote.RetrofitClient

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