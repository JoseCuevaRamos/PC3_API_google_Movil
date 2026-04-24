package com.example.historia_jazz.data.remote

import com.example.historia_jazz.data.model.BooksResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface BooksApiService {
    @GET("volumes")
    suspend fun searchVolumes(
        @Query("q") query: String,
        @Query("maxResults") maxResults: Int = 20
    ): BooksResponseDto
}

