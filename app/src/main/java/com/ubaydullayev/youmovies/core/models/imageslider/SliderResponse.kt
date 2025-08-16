package com.ubaydullayev.youmovies.core.models.imageslider


import com.google.gson.annotations.SerializedName
import com.ubaydullayev.youmovies.core.models.BaseModel

data class SliderResponse(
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
        return TYPE_IMAGE_SLIDER
    }

}