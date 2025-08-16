package com.ubaydullayev.youmovies.ui.main.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ubaydullayev.youmovies.core.di.ResultWrapper
import com.ubaydullayev.youmovies.core.models.imageslider.SliderResponse
import com.ubaydullayev.youmovies.core.models.nowplaying.NowPlayingResponse
import com.ubaydullayev.youmovies.core.models.trending.TrendingResponse
import com.ubaydullayev.youmovies.core.models.upcoming.UpcomingResponse
import com.ubaydullayev.youmovies.core.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository
) : ViewModel() {

    val successTrending = MutableLiveData<TrendingResponse>()
    val successNowPlaying = MutableLiveData<NowPlayingResponse>()
    val successUpcoming = MutableLiveData<UpcomingResponse>()
    val successImageSlider = MutableLiveData<SliderResponse>()

    val error = MutableLiveData<String>()
    val errorNetwork = MutableLiveData<String>()

    fun getTrending() {

        viewModelScope.launch {
            when (val result = repository.loadTrending()) {
                is ResultWrapper.ErrorResponse -> {
                    error.value = result.error.toString()
                }

                is ResultWrapper.NetworkError -> {
                    errorNetwork.value = "Network Error"
                }

                is ResultWrapper.Success -> {
                    result.response?.let { successTrending.value = it }
                }

            }
        }
    }

    fun getNowPlaying() {

        viewModelScope.launch {
            when (val result = repository.loadNowPlaying()) {
                is ResultWrapper.ErrorResponse -> {
                    error.value = result.error.toString()
                }

                is ResultWrapper.NetworkError -> {
                    errorNetwork.value = "Network Error"
                }

                is ResultWrapper.Success -> {
                    result.response?.let { successNowPlaying.value = it }
                }

            }
        }
    }

    fun getNowUpcoming() {

        viewModelScope.launch {
            when (val result = repository.loadUpcoming()) {
                is ResultWrapper.ErrorResponse -> {
                    error.value = result.error.toString()
                }

                is ResultWrapper.NetworkError -> {
                    errorNetwork.value = "Network Error"
                }

                is ResultWrapper.Success -> {
                    result.response?.let { successUpcoming.value = it }
                }

            }
        }
    }

    fun getImageSlider() {

        viewModelScope.launch {
            when (val result = repository.loadImageSlider()) {
                is ResultWrapper.ErrorResponse -> {
                    error.value = result.error.toString()
                }

                is ResultWrapper.NetworkError -> {
                    errorNetwork.value = "Network Error"
                }

                is ResultWrapper.Success -> {
                    result.response?.let { successImageSlider.value = it }
                }

            }
        }
    }
}