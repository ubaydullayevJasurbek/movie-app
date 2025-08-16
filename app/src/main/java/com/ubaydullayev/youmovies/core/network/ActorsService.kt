package com.ubaydullayev.youmovies.core.network

import com.ubaydullayev.youmovies.core.models.actors.ActorsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ActorsService {

    @GET("/3/movie/{movie_id}/credits")
    suspend fun getActorsMovies(
        @Path("movie_id") id: Int,
        @Query("api_key") apiKey: String
    ): Response<ActorsResponse>
}