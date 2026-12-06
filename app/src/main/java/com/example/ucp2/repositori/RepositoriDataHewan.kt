package com.example.ucp2.repositori

import com.example.ucp2.modeldata.DataHewan

interface RepositoriDataHewan {
    suspend fun getDataHewan(): List<DataHewan>
}