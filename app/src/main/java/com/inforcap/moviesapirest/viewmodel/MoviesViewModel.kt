package com.inforcap.moviesapirest.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.inforcap.moviesapirest.models.MovieEntity
import com.inforcap.moviesapirest.network.RetrofitClient
import kotlinx.coroutines.launch

class MoviesViewModel : ViewModel() {

    val movies = MutableLiveData<List<MovieEntity>>()
    val isLoading = MutableLiveData<Boolean>()

    fun getMovies() {
        viewModelScope.launch {
            isLoading.value = true

            try {
                val response = RetrofitClient.apiService.getMovies()

                // Disney API → usamos "data" en vez de "results"
                movies.value = response.data

            } catch (e: Exception) {
                movies.value = emptyList()
            }

            isLoading.value = false
        }
    }
}
