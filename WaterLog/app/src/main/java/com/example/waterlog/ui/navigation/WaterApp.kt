package com.example.waterlog.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.waterlog.ui.screens.AddWaterScreen
import com.example.waterlog.ui.screens.DetailScreen
import com.example.waterlog.ui.screens.HomeScreen
import com.example.waterlog.ui.WaterViewModel


@Composable
fun WaterApp() {
    // for navigating. Also, "remember"  stores the object in memory so it is not reset when the UI redraws (recomposes).
    val navController = rememberNavController()
    // Create ONE ViewModel here and share it with all three screens, so they all see the same data.
    // pass Factory so it knows how to build it (it needs the database).
    val viewModel: WaterViewModel = viewModel(factory = WaterViewModel.Factory)

    // NavHost = the screen area. startDestination = which screen opens first (the route named "home").
    NavHost(navController = navController, startDestination = "home") {
        // Route "home" -> show the Home screen. A route is just a name (text) for a screen.
        composable("home") { 
            HomeScreen(navController = navController, viewModel = viewModel) 
        }
        // Route "add" -> show the Add screen. Reached with navController.navigate("add")
        composable("add") { 
            AddWaterScreen(navController = navController, viewModel = viewModel) 
        }
        // Route "detail" -> show the Detail screen. Reached with navController.navigate("detail")
        composable("detail") { 
            DetailScreen(navController = navController, viewModel = viewModel) 
        }
    }
}
