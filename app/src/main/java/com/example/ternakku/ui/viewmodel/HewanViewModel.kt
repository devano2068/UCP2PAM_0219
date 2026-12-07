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
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.launch

data class HewanListState(
    val isLoading: Boolean = false,
    val items: List<Hewan> = emptyList(),
    val query: String = "",
    val error: String? = null,
    val sessionExpired: Boolean = false
) {
    // Fitur Search: filter berdasarkan nama, jenis, atau status
    val filtered: List<Hewan>
        get() = if (query.isBlank()) items else items.filter {
            it.nama.contains(query, ignoreCase = true) ||
                    it.jenis.contains(query, ignoreCase = true) ||
                    it.status.contains(query, ignoreCase = true)
        }
}

class HewanViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as TernakApp
    private val repository = HewanRepository(app.api)

    var state by mutableStateOf(HewanListState())
        private set

    fun load() {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)
            when (val result = repository.getAll()) {
                is Resource.Success -> state = state.copy(
                    isLoading = false,
                    items = result.data.data
                )
                is Resource.Error -> state = state.copy(
                    isLoading = false,
                    error = result.message,
                    sessionExpired = result.message.contains("token", ignoreCase = true)
                )
            }
        }
    }

    fun onQueryChange(query: String) {
        state = state.copy(query = query)
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            when (val result = repository.delete(id)) {
                is Resource.Success -> load()
                is Resource.Error -> state = state.copy(error = result.message)
            }
        }
    }

    fun clearError() {
        state = state.copy(error = null)
    }
}