package com.example.ucp2.apiservice

import com.example.ucp2.modeldata.DataRegister
import com.example.ucp2.modeldata.LoginRequest
import com.example.ucp2.modeldata.LoginResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AccountApiService {

    @POST("register")
    suspend fun postRegister(
        @Body dataRegister: DataRegister
    ): retrofit2.Response<Void>

    @POST("login")
    suspend fun postLogin(
        @Body dataLogin: LoginRequest
    ): retrofit2.Response<LoginResponse>
}