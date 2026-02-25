package com.example.practica2.data

import retrofit2.http.GET

interface MovieApi {

    @GET("films")
    suspend fun getMovies(): List<Movie>
}