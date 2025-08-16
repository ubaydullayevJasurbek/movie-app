package com.ubaydullayev.youmovies.core.network

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ubaydullayev.youmovies.ui.main.save.SavedMovieDao
import com.ubaydullayev.youmovies.ui.main.save.SavedMoviesEntity

@Database(entities = [SavedMoviesEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun savedMovieDao(): SavedMovieDao
}
