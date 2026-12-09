package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.HewanDetailResponse
import com.example.ucp2.repositori.RepositoriDataHewan
import com.example.ucp2.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

sealed interface StatusUIDetail {
    data class Success(val satuHewan: HewanDetailResponse) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriDataHewan: RepositoriDataHewan
) : ViewModel() {
    private val idHewan: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    init {
        getSatuHewan()
    }

    fun getSatuHewan() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading
            statusUIDetail = try {
                StatusUIDetail.Success(
                    satuHewan = repositoriDataHewan.getSatuHewan(idHewan)
                )
            } catch (e: IOException) {
                StatusUIDetail.Error
            } catch (e: HttpException) {
                StatusUIDetail.Error
            }
        }
    }

    suspend fun hapusSatuHewan() {
        val resp: Response<Void> = repositoriDataHewan.hapusSatuHewan(idHewan)
        if (resp.isSuccessful) {
            println("Sukses Hapus Data: ${resp.message()}")
        } else {
            println("Gagal Hapus Data: ${resp.errorBody()}")
        }
    }
}