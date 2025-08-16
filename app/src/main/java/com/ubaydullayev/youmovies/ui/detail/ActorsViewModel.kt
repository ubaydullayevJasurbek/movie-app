package com.ubaydullayev.youmovies.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ubaydullayev.youmovies.core.di.ResultWrapper
import com.ubaydullayev.youmovies.core.models.actors.Cast
import com.ubaydullayev.youmovies.core.repository.ActorsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ActorsViewModel @Inject constructor(
    private val repo: ActorsRepository
) : ViewModel() {

    private val _movieCredits = MutableLiveData<List<Cast>>()
    val movieCredits: LiveData<List<Cast>> get() = _movieCredits

    fun fetchMovieCredits(movieId: Int) {
        viewModelScope.launch {
            when (val response = repo.getMovieCredits(movieId)) {
                is ResultWrapper.Success -> {
                    _movieCredits.postValue(response.response?.cast ?: emptyList())
                }
                is ResultWrapper.ErrorResponse<*> -> {
                    _movieCredits.postValue(emptyList())
                }
                is ResultWrapper.NetworkError -> {
                    _movieCredits.postValue(emptyList())
                }
            }
        }
    }
}
