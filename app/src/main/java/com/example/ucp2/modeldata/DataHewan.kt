package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable
import kotlin.String

@Serializable
data class DataHewan(
    val id: Int,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String?,
    val harga: Int,
    val status: String
)

data class UIStateHewan(
    val detailHewan: DetailHewan = DetailHewan(),
    val isEntryValid: Boolean = false
)