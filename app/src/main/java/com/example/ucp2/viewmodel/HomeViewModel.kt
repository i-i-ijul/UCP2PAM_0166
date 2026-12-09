package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.DataHewan
import com.example.ucp2.repositori.RepositoriDataHewan
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface StatusUiHewan {
    data class Success(val hewan: List<DataHewan> = emptyList()) : StatusUiHewan
    object Error : StatusUiHewan
    object Loading : StatusUiHewan
}
