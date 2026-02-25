package com.example.practica2.ui.screens

import com.example.practica2.data.Movie

sealed class UiState {
    object Loading : UiState()
    data class Success(val movies: List<Movie>) : UiState()
    data class Error(val message: String) : UiState()
}