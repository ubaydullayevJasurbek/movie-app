package com.ubaydullayev.youmovies.core.models.upcoming


import com.google.gson.annotations.SerializedName
import com.ubaydullayev.youmovies.core.models.BaseModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class UpcomingResponse(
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
): BaseModel(){
    override fun getType(): Int {
        return TYPE_UPCOMING
    }

}