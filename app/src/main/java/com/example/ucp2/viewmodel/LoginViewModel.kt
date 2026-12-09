package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.LoginRequest
import com.example.ucp2.repositori.RepositoriDataAccount
import kotlinx.coroutines.launch
import com.example.ucp2.repositori.TokenManager

class LoginViewModel(
    private val repositoriDataAccount: RepositoriDataAccount,
    private val tokenManager: TokenManager
) : ViewModel() {

    fun login(
        email: String,
        password: String,
        onLoginSuccess: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val dataLogin = LoginRequest(
                    email = email,
                    password = password
                )

                val response = repositoriDataAccount.postLogin(dataLogin)

                if (response.isSuccessful) {
                    val token = response.body()?.token

                    if (token != null) {
                        tokenManager.saveToken(token)

                        println("Login berhasil dan token tersimpan")
                        onLoginSuccess(token)
                    } else {
                        println("Token tidak ditemukan")
                    }
                } else {
                    println("Login gagal: ${response.code()}")
                }

            } catch (e: Exception) {
                println("Error Login: ${e.message}")
            }
        }
    }
}