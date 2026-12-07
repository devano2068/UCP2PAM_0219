package com.example.ternakku.data

import org.json.JSONObject
import retrofit2.Response
import java.io.IOException

sealed class Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
}

fun <T> Response<T>.errorMessage(): String = try {
    JSONObject(errorBody()?.string() ?: "").optString("message", "Terjadi kesalahan")
} catch (e: Exception) {
    "Terjadi kesalahan (kode ${code()})"
}

suspend fun <T> safeCall(call: suspend () -> Response<T>): Resource<T> = try {
    val response = call()
    val body = response.body()
    if (response.isSuccessful && body != null) {
        Resource.Success(body)
    } else {
        Resource.Error(response.errorMessage())
    }
} catch (e: IOException) {
    Resource.Error("Tidak dapat terhubung ke server")
} catch (e: Exception) {
    Resource.Error(e.message ?: "Terjadi kesalahan")
}