package com.example.practica2.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object MovieRepository {

    private val api: MovieApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://ghibliapi.vercel.app/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MovieApi::class.java)
    }

    suspend fun getMovies(): List<Movie> {
        return api.getMovies()
    }
}