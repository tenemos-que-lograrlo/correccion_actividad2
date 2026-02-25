package com.example.practica2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practica2.ui.screens.MovieScreen
import com.example.practica2.ui.theme.Practica2Theme
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.practica2.ui.screens.DetailScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navController = rememberNavController()

            NavHost(navController, startDestination = "list") {

                composable("list") {
                    MovieScreen(navController)
                }

                composable(
                    route = "detail/{movieId}",
                    arguments = listOf(
                        navArgument("movieId") { type = NavType.StringType }
                    )
                ) { backStackEntry ->

                    val movieId = backStackEntry.arguments?.getString("movieId") ?: ""

                    DetailScreen(movieId, navController)
                }
            }
        }
    }
}