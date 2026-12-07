package com.devano.ternaku.data.repository

import com.devano.ternaku.data.model.HewanRequest
import com.devano.ternaku.data.remote.ApiService
import com.devano.ternaku.data.safeCall

class HewanRepository(private val api: ApiService) {

    suspend fun getAll() = safeCall { api.getHewan() }

    suspend fun getById(id: Int) = safeCall { api.getHewanById(id) }

    suspend fun create(body: HewanRequest) = safeCall { api.createHewan(body) }

    suspend fun update(id: Int, body: HewanRequest) = safeCall { api.updateHewan(id, body) }

    suspend fun delete(id: Int) = safeCall { api.deleteHewan(id) }
}