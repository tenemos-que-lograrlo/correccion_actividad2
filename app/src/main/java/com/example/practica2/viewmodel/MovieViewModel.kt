package com.example.practica2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practica2.data.MovieRepository
import com.example.practica2.ui.screens.UiState
import kotlinx.coroutines.launch
import androidx.compose.runtime.*

class MovieViewModel : ViewModel() {

    var uiState by mutableStateOf<UiState>(UiState.Loading)
        private set

    init {
        fetchMovies()
    }

    private fun fetchMovies() {
        viewModelScope.launch {
            try {
                val movies = MovieRepository.getMovies()
                uiState = UiState.Success(movies)
            } catch (e: Exception) {
                uiState = UiState.Error("Error al cargar películas")
            }
        }
    }
}