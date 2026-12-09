package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class HewanDetailResponse(
    val success: Boolean,
    val message: String,
    val data: DataHewan
)