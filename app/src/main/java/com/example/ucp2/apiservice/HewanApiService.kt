package com.example.ucp2.apiservice
import com.example.ucp2.modeldata.DataHewan
import com.example.ucp2.modeldata.HewanDetailResponse
import com.example.ucp2.modeldata.HewanResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface HewanApiService {

    @GET("hewan")
    suspend fun getHewan(): HewanResponse

    @GET("hewan/{id}")
    suspend fun getSatuHewan(
        @Path("id") id: Int
    ): HewanDetailResponse

    @POST("hewan")
    suspend fun postHewan(
        @Body dataHewan: DataHewan
    ): Response<Void>

    @PUT("hewan/{id}")
    suspend fun editSatuHewan(
        @Path("id") id: Int,
        @Body dataHewan: DataHewan
    ): Response<Void>

    @DELETE("hewan/{id}")
    suspend fun hapusSatuHewan(
        @Path("id") id: Int
    ): Response<Void>
}