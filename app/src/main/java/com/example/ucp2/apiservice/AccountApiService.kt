package com.example.ucp2.apiservice

import com.example.ucp2.modeldata.DataAccount
import okhttp3.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AccountApiService {
    @POST("register")
    suspend fun postRegister(@Body dataAccount: DataAccount): retrofit2.Response<Void>

    @POST("login")
    suspend fun postLogin(@Body dataAccount: DataAccount): retrofit2.Response<Void>
}