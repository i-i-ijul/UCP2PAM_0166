package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ucp2.repositori.ContainerDataHewan
import com.example.ucp2.repositori.AplikasiDataHewan

fun CreationExtras.aplikasiDataHewan(): AplikasiDataHewan = (
        this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiDataHewan
        )

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { HomeViewModel(aplikasiDataHewan().container.repositoriDataHewan) }
        initializer { EntryViewModel(aplikasiDataHewan().container.repositoriDataHewan) }
        initializer {
            DetailViewModel(
                this.createSavedStateHandle(),
                aplikasiDataHewan().container.repositoriDataHewan
            )
        }
        initializer {
            EditViewModel(
                this.createSavedStateHandle(),
                aplikasiDataHewan().container.repositoriDataHewan
            )
        }
        initializer {
            LoginViewModel(
                repositoriDataAccount = aplikasiDataHewan().container.repositoriDataAccount,
                tokenManager = aplikasiDataHewan().container.tokenManager
            )
        }
        initializer {
            RegisterViewModel(
                aplikasiDataHewan().container.repositoriDataAccount
            )
        }
    }
}