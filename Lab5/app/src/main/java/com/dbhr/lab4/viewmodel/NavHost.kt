package com.dbhr.lab4.viewmodel

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dbhr.lab4.TaskApplication
import com.dbhr.lab4.data.TaskRepository
import com.dbhr.lab4.ui.HomeScreen
import com.dbhr.lab4.ui.TODOScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    
    val context = LocalContext.current
    val application = context.applicationContext as TaskApplication
    val repository = TaskRepository(application.database.taskDao())
    
    val viewModel: GeneralViewModel = viewModel(
        factory = GeneralViewModelFactory(repository)
    )

    NavHost(
        navController = navController,
        startDestination = "home_screen",
        modifier = modifier
    ) {
        composable("home_screen") {
            HomeScreen(onNavigateToList = {
                navController.navigate("todo_screen")
            })
        }

        composable("todo_screen") {
            TODOScreen(viewModel = viewModel)
        }
    }
}