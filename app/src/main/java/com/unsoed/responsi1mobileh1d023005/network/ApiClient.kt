package com.unsoed.responsi1mobileh1d023005.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Sesuai Pertemuan 4, halaman 13
object ApiClient {

    // by lazy: artinya "Pabrik" ini hanya akan dibuat
    // saat pertama kali dibutuhkan, tidak di awal.
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL) // BASE_URL ini diambil dari file ApiService.kt
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Ini adalah 'service' yang akan kita panggil dari ViewModel
    val service: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}