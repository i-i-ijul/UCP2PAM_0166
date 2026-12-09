package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataRegister(
    val username: String = "",
    val email: String = "",
    val password: String = ""
)

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)