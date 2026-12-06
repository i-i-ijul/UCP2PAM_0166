package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataHewan(
    val id: Int,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String?,
    val harga: Int,
    val status: String
)