package com.ubaydullayev.youmovies.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ubaydullayev.youmovies.core.di.ResultWrapper
import com.ubaydullayev.youmovies.core.models.actors.ActorsResponse
import com.ubaydullayev.youmovies.core.models.actors.Cast
import com.ubaydullayev.youmovies.core.models.detail.DetailResponse
import com.ubaydullayev.youmovies.core.repository.DetailRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(private val repo: DetailRepository) : ViewModel() {

    private val _movieDetail = MutableLiveData<DetailResponse>()
    val movieVideoKey = MutableLiveData<String?>()
    val movieDetail: LiveData<DetailResponse> = _movieDetail

    private val _movieDetailError = MutableLiveData<Any>()

    val movieDetailError: LiveData<Any> = _movieDetailError


    fun getMovieVideo(movieId: Int){
        viewModelScope.launch {
            val result = repo.getMovieVideo(movieId)
            if (result is ResultWrapper.Success){
                val videos = result.response?.results
                val trailer = videos?.firstOrNull { it.type == "Trailer" && it.site == "YouTube" }
                movieVideoKey.postValue(trailer?.key)
            }else{
                movieVideoKey.postValue(null)
            }
        }
    }

    fun fetchMovieDetail(movieId: Int) {
        viewModelScope.launch {
            val response = repo.getMovieDetail(movieId)
            when (response) {
                is ResultWrapper.ErrorResponse<Any> -> response.error.let {
                    _movieDetailError.value = it
                }

                is ResultWrapper.NetworkError -> response.error.let {
                    _movieDetailError.value = it
                }

                is ResultWrapper.Success<DetailResponse> -> response.response.let {
                    _movieDetail.value = it
                }
            }
        }
    }


}
