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

    var searchNama by mutableStateOf("")
        private set

    var filterJenis by mutableStateOf("Semua Jenis")
        private set

    fun updateSearchNama(nama: String) {
        searchNama = nama
    }

    fun updateFilterJenis(jenis: String) {
        filterJenis = jenis
    }

    val daftarJenis: List<String>
        get() {
            val data = (listHewan as? StatusUiHewan.Success)?.hewan
                ?: emptyList()

            return data.map { it.jenis }
                .distinct()
                .sorted()
        }

    val hewanTerfilter: List<DataHewan>
        get() {
            val data = (listHewan as? StatusUiHewan.Success)?.hewan
                ?: emptyList()

            return data.filter { hewan ->
                val cocokNama = hewan.nama.contains(
                    searchNama,
                    ignoreCase = true
                )

                val cocokJenis = filterJenis == "Semua Jenis" ||
                        hewan.jenis == filterJenis

                cocokNama && cocokJenis
            }
        }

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