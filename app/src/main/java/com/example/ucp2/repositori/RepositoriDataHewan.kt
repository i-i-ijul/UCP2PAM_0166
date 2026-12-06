package com.example.ucp2.repositori

import com.example.ucp2.modeldata.DataHewan

interface RepositoriDataHewan {
    suspend fun getDataHewan(): List<DataHewan>
    suspend fun postDataHewan(dataHewan: DataHewan): retrofit2.Response<Void>
    suspend fun getSatuHewan(id: Int): DataHewan
    suspend fun editSatuHewan(id: Int, dataHewan: DataHewan): retrofit2.Response<Void>
    suspend fun hapusSatuHewan(id: Int): retrofit2.Response<Void>
}