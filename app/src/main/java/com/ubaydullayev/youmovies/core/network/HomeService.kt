package com.ubaydullayev.youmovies.core.network

import com.ubaydullayev.youmovies.core.models.imageslider.SliderResponse
import com.ubaydullayev.youmovies.core.models.nowplaying.NowPlayingResponse
import com.ubaydullayev.youmovies.core.models.trending.TrendingResponse
import com.ubaydullayev.youmovies.core.models.upcoming.UpcomingResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface HomeService {

    @GET("/3/movie/now_playing")
    suspend fun getNowPlayingMovies(@Query("api_key") apiKey: String): Response<NowPlayingResponse?>

    @GET("/3/movie/upcoming")
    suspend fun getUpcomingMovies(@Query("api_key") apiKey: String): Response<UpcomingResponse?>

    @GET("/3/movie/top_rated")
    suspend fun getTrendingMovies(@Query("api_key") apiKey: String): Response<TrendingResponse?>

    @GET("/3/movie/popular")
    suspend fun getImageSlider(@Query("api_key") apiKey: String): Response<SliderResponse?>

}

const val api_key = "38baa1e99000193b1b89c2f1d635ca42"