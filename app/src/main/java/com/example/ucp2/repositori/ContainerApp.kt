
package com.example.ucp2.repositori

import android.app.Application
import android.content.Context
import com.example.ucp2.apiservice.AccountApiService
import com.example.ucp2.apiservice.AuthInterceptor
import com.example.ucp2.apiservice.HewanApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

interface AppContainer {
    val repositoriDataHewan: RepositoriDataHewan
    val repositoriDataAccount: RepositoriDataAccount
    val tokenManager: TokenManager
}

class ContainerDataHewan(
    context: Context
) : AppContainer {

    private val appContext = context.applicationContext

    private val baseUrlAccount = "http://127.0.0.1:3000/api/v1/auth/"
    private val baseUrlHewan = "http://127.0.0.1:3000/api/v1/"

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
        isLenient = true
    }

    override val tokenManager = TokenManager(appContext)

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
        redactHeader("Authorization")
    }

    private val authInterceptor = AuthInterceptor(tokenManager)

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .build()
    private val retrofitAccount: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrlAccount)
            .addConverterFactory(
                json.asConverterFactory("application/json".toMediaType())
            )
            .client(okHttpClient)
            .build()
    }
    private val retrofitHewan: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrlHewan)
            .addConverterFactory(
                json.asConverterFactory("application/json".toMediaType())
            )
            .client(okHttpClient)
            .build()
    }

    private val retrofitServiceAccount: AccountApiService by lazy {
        retrofitAccount.create(AccountApiService::class.java)
    }

    private val retrofitServiceHewan: HewanApiService by lazy {
        retrofitHewan.create(HewanApiService::class.java)
    }

    override val repositoriDataHewan: RepositoriDataHewan by lazy {
        JaringanRepositoriDataHewan(retrofitServiceHewan)
    }

    override val repositoriDataAccount: RepositoriDataAccount by lazy {
        JaringanRepositoriDataAccount(retrofitServiceAccount)
    }
}

class AplikasiDataHewan : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataHewan(this)
    }
}
