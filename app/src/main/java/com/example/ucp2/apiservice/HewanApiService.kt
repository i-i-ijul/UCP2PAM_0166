package com.example.ucp2.apiservice
import com.example.ucp2.modeldata.DataHewan
import okhttp3.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface HewanApiService {
    @GET("hewan")
    suspend fun getHewan(): List<DataHewan>

    @POST("hewan")
    suspend fun postHewan(@Body dataHewan: DataHewan): retrofit2.Response<Void>

    @GET("hewan/{id}")
    suspend fun getSatuHewan(@Query("id") id: Int): DataHewan

    @PUT("hewan/{id}")
    suspend fun editSatuHewan(
        @Query("id") id: Int,
        @Body dataHewan: DataHewan
    ): retrofit2.Response<Void>

    @DELETE("hewan/{id}")
    suspend fun hapusSatuHewan(@Query("id") id: Int): retrofit2.Response<Void>
}