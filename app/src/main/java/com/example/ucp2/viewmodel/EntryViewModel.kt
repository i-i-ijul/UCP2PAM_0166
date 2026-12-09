package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ucp2.modeldata.DetailHewan
import com.example.ucp2.modeldata.UIStateHewan
import com.example.ucp2.modeldata.toDataHewan
import com.example.ucp2.repositori.RepositoriDataHewan
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class EntryViewModel(private val repositoriDataHewan: RepositoriDataHewan) : ViewModel() {
    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    private fun validasiInput(uiState: DetailHewan = uiStateHewan.detailHewan): Boolean {
        return with(uiState) {
            nama.isNotBlank() && jenis.isNotBlank() && tanggal_lahir.isNotBlank() && harga > 0 && status.isNotBlank()
        }
    }

    fun updateUiState(detailHewan: DetailHewan) {
        uiStateHewan = UIStateHewan(
            detailHewan = detailHewan,
            isEntryValid = validasiInput(detailHewan)
        )
    }

    suspend fun addHewan(): Boolean {
        if (!validasiInput()) return false
        return try {
            val sip: Response<Void> = repositoriDataHewan.postDataHewan(
                uiStateHewan.detailHewan.toDataHewan()
            )
            if (sip.isSuccessful) {
                println("Sukses Tambah Data: ${sip.message()}")
                true
            } else {
                println("Gagal tambah data: ${sip.code()} ${sip.errorBody()?.string()}")
                false
            }
        } catch (e: IOException) {
            println("Error jaringan saat tambah data: ${e.message}")
            false
        } catch (e: HttpException) {
            println("Error HTTP saat tambah data: ${e.message}")
            false
        }
    }
}