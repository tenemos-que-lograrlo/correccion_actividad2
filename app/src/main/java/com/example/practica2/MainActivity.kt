package com.example.practica2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.practica2.ui.screens.DetailScreen
import com.example.practica2.ui.screens.MovieScreen
import com.example.practica2.ui.theme.Practica2Theme

// ✅ Centralizar rutas
object Routes {
    const val LIST = "list"
    const val DETAIL = "detail"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica2Theme {
                val navController = rememberNavController()
                NavHost(navController, startDestination = Routes.LIST) {
                    listScreen(navController)
                    detailScreen(navController)
                }
            }
        }
    }
}

// ✅ Pantalla de lista
fun NavGraphBuilder.listScreen(navController: NavController) {
    composable(Routes.LIST) {
        MovieScreen(navController)
    }
}

// ✅ Pantalla de detalle con parámetro opcional
fun NavGraphBuilder.detailScreen(navController: NavController) {
    composable(
        route = "${Routes.DETAIL}?movieId={movieId}",
        arguments = listOf(
            navArgument("movieId") {
                type = NavType.StringType
                defaultValue = "" // valor por defecto si no se pasa nada
                nullable = true   // permite que sea opcional
            }
        )
    ) { backStackEntry ->
        val movieId = backStackEntry.arguments?.getString("movieId") ?: ""
        DetailScreen(movieId, navController)
    }
}

// ✅ Preview útil
@Preview(showBackground = true)
@Composable
fun MovieScreenPreview() {
    Practica2Theme {
        MovieScreen(navController = rememberNavController())
    }
}
