package com.ubaydullayev.youmovies.core.models.videos

import com.google.gson.annotations.SerializedName


data class VideoResponse(
    @SerializedName("id")
    val id: Int,
    @SerializedName("results")
    val results: List<Result>
)