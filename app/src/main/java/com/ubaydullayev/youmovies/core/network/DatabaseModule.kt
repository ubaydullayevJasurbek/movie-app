package com.ubaydullayev.youmovies.core.network

import android.content.Context
import androidx.room.Room
import com.ubaydullayev.youmovies.ui.main.save.SavedMovieDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    fun provideSavedMovieDao(database: AppDatabase): SavedMovieDao {
        return database.savedMovieDao()
    }

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "movies_db"
        ).fallbackToDestructiveMigration()
            .build()
    }
}
