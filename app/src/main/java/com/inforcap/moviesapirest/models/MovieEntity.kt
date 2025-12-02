package com.inforcap.moviesapirest.models

import com.google.gson.annotations.SerializedName

data class MovieEntity(

    @SerializedName("_id")
    val id: Int,

    @SerializedName("name")
    val title: String,

    @SerializedName("imageUrl")
    val posterPath: String?,

    @SerializedName("films")
    val films: List<String>?
)
