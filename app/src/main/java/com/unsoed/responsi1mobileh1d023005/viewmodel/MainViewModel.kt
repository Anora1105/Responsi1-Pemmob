// INI UNTUK FILE: MainViewModel.kt
// (Lokasi: .../viewmodel/MainViewModel.kt)

package com.unsoed.responsi1mobileh1d023005.viewmodel

import TeamResponse
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.unsoed.responsi1mobileh1d023005.network.ApiClient
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _teamData = MutableLiveData<TeamResponse>()
    private val _isLoading = MutableLiveData<Boolean>()
    private val _errorMessage = MutableLiveData<String>()

    // Data Eksternal (Hanya bisa 'dibaca' oleh View/Fragment)
    val teamData: LiveData<TeamResponse> = _teamData
    val isLoading: LiveData<Boolean> = _isLoading
    val errorMessage: LiveData<String> = _errorMessage

    // API Key kamu. Ganti "YOUR_API_KEY_HERE" dengan key-mu.
    // Sebaiknya disimpan di build.gradle, tapi untuk responsi kita taruh sini dulu
    private val API_KEY = "1737cd2253a3441e97a0c262aa6ac0bc"

    // Fungsi untuk mengambil data
    fun fetchTeamData(teamId: Int) {
        _isLoading.value = true // Mulai loading

        // Sesuai Pertemuan 4, halaman 17 (viewModelScope)
        viewModelScope.launch {
            try {
                // Panggil service dari ApiClient
                val response = ApiClient.service.getTeamInfo(teamId, API_KEY)
                _teamData.postValue(response) // Sukses
                _isLoading.postValue(false) // Selesai loading
            } catch (e: Exception) {
                // e.printStackTrace() // Boleh ditambahkan untuk debug
                _errorMessage.postValue("Gagal mengambil data: ${e.message}") // Gagal
                _isLoading.postValue(false) // Selesai loading
            }
        }
    }
}