package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataAccount (
    val id: Int = 0,
    val username: String = "",
    val password: String = "",
    val email: String = ""
)