package com.example.ternakku.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.TernakApp
import com.example.ternakku.data.Resource
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.launch

class HewanFormViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as TernakApp
    private val repository = HewanRepository(app.api)

    var isLoading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set
    var hewan by mutableStateOf<Hewan?>(null)
        private set

    fun load(id: Int) {
        viewModelScope.launch {
            isLoading = true
            when (val result = repository.getById(id)) {
                is Resource.Success -> hewan = result.data.data
                is Resource.Error -> error = result.message
            }
            isLoading = false
        }
    }

    fun save(
        id: Int?,
        nama: String,
        jenis: String,
        tanggalLahir: String,
        harga: String,
        status: String,
        onSuccess: () -> Unit
    ) {
        val hargaInt = harga.trim().toIntOrNull()
        val validation = when {
            nama.isBlank() -> "Nama wajib diisi"
            jenis.isBlank() -> "Jenis wajib diisi"
            hargaInt == null || hargaInt < 0 -> "Harga harus berupa angka"
            tanggalLahir.isNotBlank() &&
                    !Regex("""\d{4}-\d{2}-\d{2}""").matches(tanggalLahir.trim()) ->
                "Format tanggal harus YYYY-MM-DD"
            else -> null
        }
        if (validation != null) {
            error = validation
            return
        }

        val body = HewanRequest(
            nama = nama.trim(),
            jenis = jenis.trim(),
            tanggal_lahir = tanggalLahir.trim().ifBlank { null },
            harga = hargaInt!!,
            status = status
        )

        viewModelScope.launch {
            isLoading = true
            val result = if (id == null) repository.create(body) else repository.update(id, body)
            isLoading = false
            when (result) {
                is Resource.Success -> onSuccess()
                is Resource.Error -> error = result.message
            }
        }
    }

    fun clearError() {
        error = null
    }
}