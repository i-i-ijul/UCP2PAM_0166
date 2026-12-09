package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class HewanResponse(
    val success: Boolean,
    val message: String,
    val data: List<DataHewan>
)