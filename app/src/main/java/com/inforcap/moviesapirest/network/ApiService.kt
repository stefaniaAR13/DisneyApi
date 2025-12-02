package com.inforcap.moviesapirest.network

import com.inforcap.moviesapirest.network.response.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    // DisneyAPI: https://api.disneyapi.dev/character?page=1
    @GET("character")
    suspend fun getMovies(
        @Query("page") page: Int = 1
    ): MovieResponse
}
