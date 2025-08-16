package com.ubaydullayev.youmovies.core.repository

import androidx.lifecycle.LiveData
import com.ubaydullayev.youmovies.ui.main.save.SavedMovieDao
import com.ubaydullayev.youmovies.ui.main.save.SavedMoviesEntity
import javax.inject.Inject

class SaveRepository @Inject constructor(
    private val dao: SavedMovieDao
) {

    fun isSaved(movieId: Int): LiveData<Boolean> {
        return dao.isMovieSaved(movieId)
    }

    fun getSavedMovies() = dao.getSavedMovies()
    suspend fun saveMovie(movie: SavedMoviesEntity) = dao.insert(movie)
    suspend fun deleteMovie(movie: SavedMoviesEntity) = dao.delete(movie)

    fun isMovieSaved(movieId: Int) = dao.isMovieSaved(movieId)


}
