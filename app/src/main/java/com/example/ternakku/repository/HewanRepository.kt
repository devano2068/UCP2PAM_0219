package com.example.ternakku.data.repository

import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.remote.ApiService
import com.example.ternakku.data.safeCall

class HewanRepository(private val api: ApiService) {

    suspend fun getAll() = safeCall { api.getHewan() }

    suspend fun getById(id: Int) = safeCall { api.getHewanById(id) }

    suspend fun create(body: HewanRequest) = safeCall { api.createHewan(body) }

    suspend fun update(id: Int, body: HewanRequest) = safeCall { api.updateHewan(id, body) }

    suspend fun delete(id: Int) = safeCall { api.deleteHewan(id) }
}