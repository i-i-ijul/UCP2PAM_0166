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

class HomeViewModel(private val repositoriDataHewan: RepositoriDataHewan) : ViewModel() {
    var listHewan: StatusUiHewan by mutableStateOf(StatusUiHewan.Loading)
        private set

    init {
        loadHewan()
    }

    fun loadHewan() {
        viewModelScope.launch {
            listHewan = StatusUiHewan.Loading
            listHewan = try {
                val response = repositoriDataHewan.getDataHewan()

                if (response.success) {
                    StatusUiHewan.Success(response.data)
                } else {
                    StatusUiHewan.Error
                }            } catch (e: IOException) {
                println("Error IO loadHewan: ${e.message}")
                StatusUiHewan.Error
            } catch (e: HttpException) {
                println("Error HTTP loadHewan: ${e.message}")
                StatusUiHewan.Error
            } catch (e: Exception) {
                println("Error lain loadHewan: ${e.message}")
                StatusUiHewan.Error
            }
        }
    }
}