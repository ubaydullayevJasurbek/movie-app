package com.ubaydullayev.youmovies.core.repository

import androidx.room.Query
import com.ubaydullayev.youmovies.core.models.search.Result
import com.ubaydullayev.youmovies.core.models.search.SearchResponse
import com.ubaydullayev.youmovies.core.network.SearchService
import javax.inject.Inject

class SearchRepository @Inject constructor(
    private val api: SearchService
){
    suspend fun searchMovies(query: String): List<Result> {
        val response = api.searchMovies(query)
        return response.results
    }
}