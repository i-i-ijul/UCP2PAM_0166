package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.DataRegister
import com.example.ucp2.repositori.RepositoriDataAccount
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val repositoriDataAccount: RepositoriDataAccount
) : ViewModel() {

    fun register(username: String, email: String, password: String) {
        viewModelScope.launch {
            val dataRegister = DataRegister(
                username = username,
                email = email,
                password = password
            )

            val response = repositoriDataAccount.postRegister(dataRegister)

            if (response.isSuccessful) {
                println("Registrasi berhasil")
            } else {
                println("Registrasi gagal: ${response.code()}")
            }
        }
    }
}