package com.ubaydullayev.youmovies.ui.main.save

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedMovieDao {
    @Query("SELECT * FROM saved_movies")
    fun getSavedMovies(): Flow<List<SavedMoviesEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: SavedMoviesEntity)

    @Delete
    suspend fun delete(movie: SavedMoviesEntity)

    // 🔹 Film saqlanganmi-yo‘qmi tekshirish
    @Query("SELECT EXISTS(SELECT 1 FROM saved_movies WHERE id = :movieId)")
    fun isMovieSaved(movieId: Int): LiveData<Boolean>
}
