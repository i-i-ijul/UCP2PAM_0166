package com.example.ucp2.repositori

import com.example.ucp2.apiservice.AccountApiService
import com.example.ucp2.modeldata.DataRegister
import com.example.ucp2.modeldata.LoginRequest
import com.example.ucp2.modeldata.LoginResponse
import retrofit2.Response

interface RepositoriDataAccount {

    suspend fun postRegister(
        dataRegister: DataRegister
    ): Response<Void>

    suspend fun postLogin(
        dataLogin: LoginRequest
    ): Response<LoginResponse>
}
