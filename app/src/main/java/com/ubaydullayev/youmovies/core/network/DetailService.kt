package com.ubaydullayev.youmovies.core.network

import com.ubaydullayev.youmovies.core.models.detail.DetailResponse
import com.ubaydullayev.youmovies.core.models.videos.VideoResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface DetailService {


    @GET("/3/movie/{movie_id}")
    suspend fun getDetailMovies(
        @Path("movie_id") id: Int,
        @Query("api_key") apiKey: String
    ): Response<DetailResponse>


    @GET("/3/movie/{movie_id}/videos")
    suspend fun getVideoMovies(
        @Path("movie_id") id: Int,
        @Query("api_key") apiKey: String
    ): Response<VideoResponse>

}