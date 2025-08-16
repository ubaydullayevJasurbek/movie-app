package com.ubaydullayev.youmovies.core.repository

import com.ubaydullayev.youmovies.core.di.ResultWrapper
import com.ubaydullayev.youmovies.core.di.parseResponse
import com.ubaydullayev.youmovies.core.models.imageslider.SliderResponse
import com.ubaydullayev.youmovies.core.models.nowplaying.NowPlayingResponse
import com.ubaydullayev.youmovies.core.models.trending.TrendingResponse
import com.ubaydullayev.youmovies.core.models.upcoming.UpcomingResponse
import com.ubaydullayev.youmovies.core.network.HomeService
import com.ubaydullayev.youmovies.core.network.api_key
import javax.inject.Inject

class HomeRepository @Inject constructor(private val service: HomeService) {


    suspend fun loadTrending(): ResultWrapper<TrendingResponse?, Any?>{
        return parseResponse{
            service.getTrendingMovies(api_key)
        }
    }
    suspend fun loadNowPlaying(): ResultWrapper<NowPlayingResponse?, Any?>{
        return parseResponse{
            service.getNowPlayingMovies(api_key)
        }
    }
    suspend fun loadUpcoming(): ResultWrapper<UpcomingResponse?, Any?>{
        return parseResponse{
            service.getUpcomingMovies(api_key)
        }
    }

    suspend fun loadImageSlider(): ResultWrapper<SliderResponse?, Any?>{
        return parseResponse{
            service.getImageSlider(api_key)
        }
    }


}