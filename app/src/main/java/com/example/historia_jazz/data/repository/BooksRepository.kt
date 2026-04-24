package com.example.historia_jazz.data.repository

import com.example.historia_jazz.data.model.Book
import com.example.historia_jazz.data.remote.BooksApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class BooksRepository {

    private val api: BooksApiService by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        Retrofit.Builder()
            .baseUrl("https://www.googleapis.com/books/v1/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BooksApiService::class.java)
    }

    suspend fun searchBooks(query: String): List<Book> {
        val response = api.searchVolumes(query)

        return (response.items ?: emptyList())
            .mapNotNull { it.volumeInfo }
            .map { info ->
                Book(
                    title = info.title ?: "(Sin título)",
                    thumbnailUrl = info.imageLinks?.thumbnail
                        ?.replace("http://", "https://")
                )
            }
    }
}

