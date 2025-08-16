package com.ubaydullayev.youmovies.ui.main.save

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.ubaydullayev.youmovies.core.repository.SaveRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SaveViewModel @Inject constructor(
    private val repository: SaveRepository
) : ViewModel() {

    val savedMovies = repository.getSavedMovies().asLiveData()

    // 🔹 Icon holatini kuzatish uchun
    private val _isSaved = MutableLiveData<Boolean>()
    val isSaved: LiveData<Boolean> get() = _isSaved

    fun saveMovie(movie: SavedMoviesEntity) {
        viewModelScope.launch {
            repository.saveMovie(movie)
            _isSaved.value = true
        }
    }
    fun deleteMovie(movie: SavedMoviesEntity) {
        viewModelScope.launch {
            repository.deleteMovie(movie)
            _isSaved.value = false
        }
    }
    // 🔹 Film saqlanganmi-yo‘qmi tekshirish
    fun checkIfMovieSaved(movieId: Int) {
        viewModelScope.launch {
            repository.isSaved(movieId)
        }
    }

    fun isSaved(movieId: Int): LiveData<Boolean>{
        return repository.isSaved(movieId)
    }
}
