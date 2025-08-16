package com.ubaydullayev.youmovies.core.repository

import com.ubaydullayev.youmovies.core.di.ResultWrapper
import com.ubaydullayev.youmovies.core.di.parseResponse
import com.ubaydullayev.youmovies.core.models.actors.ActorsResponse
import com.ubaydullayev.youmovies.core.network.ActorsService
import com.ubaydullayev.youmovies.core.network.HomeService
import com.ubaydullayev.youmovies.core.network.api_key
import javax.inject.Inject

class ActorsRepository @Inject constructor(
    private val actorService : ActorsService
) {

    suspend fun getMovieCredits(movieId: Int): ResultWrapper<ActorsResponse, Any> {
        return parseResponse {
            actorService.getActorsMovies(movieId, api_key)
        }
    }
}