package com.inforcap.moviesapirest.network.response

import com.inforcap.moviesapirest.models.MovieEntity

data class MovieResponse(
    val data: List<MovieEntity>
)
