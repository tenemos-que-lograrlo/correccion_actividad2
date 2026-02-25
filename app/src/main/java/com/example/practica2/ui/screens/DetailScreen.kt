package com.example.practica2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.practica2.viewmodel.MovieViewModel
import java.net.URLDecoder

@Composable
fun DetailScreen(
    movieId: String,
    navController: NavController,
    viewModel: MovieViewModel = viewModel()
) {

    val state = viewModel.uiState

    val movie = (state as? UiState.Success)
        ?.movies
        ?.find { it.id == movieId }

    if (movie == null) {
        Text("Película no encontrada")
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(onClick = { navController.popBackStack() }) {
            Text("Regresar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        AsyncImage(
            model = movie.image,
            contentDescription = movie.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(movie.title, style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(8.dp))

        Text("Director: ${movie.director}")
        Text("Año: ${movie.release_date}")

        Spacer(modifier = Modifier.height(12.dp))

        Text(movie.description)
    }
}