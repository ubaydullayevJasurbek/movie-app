package com.ubaydullayev.youmovies.core.models.nowplaying


import com.ubaydullayev.youmovies.core.models.BaseModel
import com.google.gson.annotations.SerializedName

data class NowPlayingResponse(
    @SerializedName("dates")
    val dates: Dates?,
    @SerializedName("page")
    val page: Int?,
    @SerializedName("results")
    val results: List<Result>?,
    @SerializedName("total_pages")
    val totalPages: Int?,
    @SerializedName("total_results")
    val totalResults: Int?
)
 : BaseModel() {
    override fun getType(): Int {
        return TYPE_NOW_PLAYING
    }
}
