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

data class DetailHewan(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    val tanggal_lahir: String = "",
    val harga: Int = 0,
    val status: String = "tersedia"
)

fun DetailHewan.toDataHewan(): DataHewan = DataHewan(
    id = id,
    nama = nama,
    jenis = jenis,
    tanggal_lahir = tanggal_lahir,
    harga = harga,
    status = status
)

fun DataHewan.toUiStateHewan(isEntryValid: Boolean = false): UIStateHewan = UIStateHewan(
    detailHewan = this.toDetailHewan(),
    isEntryValid = isEntryValid
)

fun DataHewan.toDetailHewan(): DetailHewan = DetailHewan(
    id = id,
    nama = nama,
    jenis = jenis,
    tanggal_lahir = tanggal_lahir ?: "",
    harga = harga,
    status = status
)