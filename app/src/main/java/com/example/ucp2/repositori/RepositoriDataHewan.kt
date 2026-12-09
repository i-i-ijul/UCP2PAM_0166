
package com.example.ucp2.repositori

import com.example.ucp2.apiservice.HewanApiService
import com.example.ucp2.modeldata.DataHewan
import com.example.ucp2.modeldata.HewanResponse
import com.example.ucp2.modeldata.HewanDetailResponse

interface RepositoriDataHewan {
    suspend fun getDataHewan(): HewanResponse
    suspend fun postDataHewan(dataHewan: DataHewan): retrofit2.Response<Void>
    suspend fun getSatuHewan(id: Int): HewanDetailResponse
    suspend fun editSatuHewan(id: Int, dataHewan: DataHewan): retrofit2.Response<Void>
    suspend fun hapusSatuHewan(id: Int): retrofit2.Response<Void>
}

class JaringanRepositoriDataHewan(
    private val serviceApiHewan: HewanApiService
) : RepositoriDataHewan {

    override suspend fun getDataHewan(): HewanResponse =
        serviceApiHewan.getHewan()

    override suspend fun postDataHewan(dataHewan: DataHewan): retrofit2.Response<Void> =
        serviceApiHewan.postHewan(dataHewan)

    override suspend fun getSatuHewan(id: Int): HewanDetailResponse =
        serviceApiHewan.getSatuHewan(id)

    override suspend fun editSatuHewan(id: Int, dataHewan: DataHewan): retrofit2.Response<Void> =
        serviceApiHewan.editSatuHewan(id, dataHewan)

    override suspend fun hapusSatuHewan(id: Int): retrofit2.Response<Void> =
        serviceApiHewan.hapusSatuHewan(id)
}