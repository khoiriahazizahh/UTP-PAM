package com.example.utp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.utp.view.*
import com.example.utp.viewmodel.TaskViewModel

@Composable
fun NavGraph(viewModel: TaskViewModel) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "home") {

        composable("home") {
            HomeScreen(navController, viewModel)
        }

        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0
            DetailScreen(navController, viewModel, id)
        }
    }
}