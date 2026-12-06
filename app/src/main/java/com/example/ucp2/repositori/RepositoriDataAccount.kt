package com.example.ucp2.repositori

import com.example.ucp2.modeldata.DataAccount

interface RepositoriDataAccount {
    suspend fun getDataAccount(): List<DataAccount>
}