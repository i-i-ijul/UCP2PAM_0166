package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val message: String,
    val token: String,
    val user: DataUser
)

@Serializable
data class DataUser(
    val id: String,
    val username: String
)