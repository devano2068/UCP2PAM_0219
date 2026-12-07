package com.example.ternakku.data.model

data class LoginRequest(val email: String, val password: String)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

data class UserDto(val id: String, val username: String)

data class LoginResponse(
    val message: String,
    val token: String,
    val user: UserDto
)

data class RegisterResponse(val message: String)

data class Hewan(
    val id: Int? = null,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String? = null,
    val harga: Int,
    val status: String = "tersedia"
)

data class HewanRequest(
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String? = null,
    val harga: Int,
    val status: String = "tersedia"
)

data class HewanListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Hewan>
)

data class HewanResponse(
    val success: Boolean,
    val message: String,
    val data: Hewan?
)

data class BasicResponse(
    val success: Boolean? = null,
    val message: String? = null
)