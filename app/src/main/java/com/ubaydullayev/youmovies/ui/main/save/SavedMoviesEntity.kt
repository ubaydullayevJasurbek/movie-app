package com.ubaydullayev.youmovies.ui.main.save

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_movies")
data class SavedMoviesEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val posterPath : String,
    val releaseDate: String,
    val textOverride : String,
    val voteAverage : Double
)
