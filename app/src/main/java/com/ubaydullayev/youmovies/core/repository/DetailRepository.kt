package com.ubaydullayev.youmovies.core.repository

import com.ubaydullayev.youmovies.core.di.ResultWrapper
import com.ubaydullayev.youmovies.core.di.parseResponse
import com.ubaydullayev.youmovies.core.models.actors.ActorsResponse
import com.ubaydullayev.youmovies.core.models.detail.DetailResponse
import com.ubaydullayev.youmovies.core.models.videos.VideoResponse
import com.ubaydullayev.youmovies.core.network.DetailService
import com.ubaydullayev.youmovies.core.network.api_key
import javax.inject.Inject

class DetailRepository @Inject constructor(
    private val api: DetailService
) {

    suspend fun getMovieDetail(movieId: Int): ResultWrapper<DetailResponse, Any> {
        return parseResponse<DetailResponse, Any> {
            api.getDetailMovies(movieId, api_key)
        }
    }

    suspend fun getMovieVideo(movieId: Int): ResultWrapper<VideoResponse, Any> {
        return parseResponse {
            api.getVideoMovies(movieId, api_key)
        }
    }


}

