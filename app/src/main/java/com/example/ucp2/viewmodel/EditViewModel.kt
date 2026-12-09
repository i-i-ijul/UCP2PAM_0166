package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.DetailHewan
import com.example.ucp2.modeldata.UIStateHewan
import com.example.ucp2.modeldata.toDataHewan
import com.example.ucp2.modeldata.toUiStateHewan
import com.example.ucp2.repositori.RepositoriDataHewan
import com.example.ucp2.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import retrofit2.Response

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriDataHewan: RepositoriDataHewan
) : ViewModel() {
    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    private val idHewan: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    init {
        viewModelScope.launch {
            uiStateHewan = repositoriDataHewan.getSatuHewan(idHewan)
                .data
                .toUiStateHewan(isEntryValid = true)
        }
    }

    fun updateUiState(detailHewan: DetailHewan) {
        uiStateHewan = UIStateHewan(
            detailHewan = detailHewan,
            isEntryValid = validasiInput(detailHewan)
        )
    }

    private fun validasiInput(uiState: DetailHewan = uiStateHewan.detailHewan): Boolean {
        return with(uiState) {
            nama.isNotBlank() && jenis.isNotBlank() && tanggal_lahir.isNotBlank() && harga > 0 && status.isNotBlank()
        }
    }

    suspend fun editSatuHewan() {
        if (validasiInput(uiStateHewan.detailHewan)) {
            val call: Response<Void> = repositoriDataHewan.editSatuHewan(
                idHewan,
                uiStateHewan.detailHewan.toDataHewan()
            )
            if (call.isSuccessful) {
                println("Update Sukses: ${call.message()}")
            } else {
                println("Update Error: ${call.errorBody()}")
            }
        }
    }
}