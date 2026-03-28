package com.example.practica2.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.practica2.viewmodel.MovieViewModel

@Composable
fun MovieScreen(
    navController: NavController,
    viewModel: MovieViewModel = viewModel()
) {
    val state = viewModel.uiState

    when (state) {

        is UiState.Loading -> {
            Box(Modifier.fillMaxSize()) {
                CircularProgressIndicator(
                    modifier = Modifier.align(androidx.compose.ui.Alignment.Center)
                )
            }
        }

        is UiState.Success -> {
            LazyColumn(
                contentPadding = PaddingValues(16.dp)
            ) {
                items(state.movies) { movie ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .clickable {
                                navController.navigate("detail/${movie.id}")
                            }
                    ) {
                        AsyncImage(
                            model = movie.image,
                            contentDescription = movie.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // ✅ Mostrar datos adicionales
                        Text(
                            text = movie.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Director: ${movie.director}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = "Año: ${movie.year}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = movie.description,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 3 // muestra solo un resumen
                        )
                    }
                }
            }
        }

        is UiState.Error -> {
            Text(text = state.message)
        }
    }
}
