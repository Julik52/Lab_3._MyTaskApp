package com.example.mytasks_lab3.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mytasks_lab3.ui.theme.screens.AddTaskScreen
import com.example.mytasks_lab3.ui.theme.screens.DetailsTaskScreen
import com.example.mytasks_lab3.ui.theme.screens.TasksListScreen
import com.example.mytasks_lab3.viewmodel.TaskViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: TaskViewModel = viewModel()

    NavHost(navController = navController, startDestination = "list") {

        composable("list") {
            TasksListScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            route = "add?taskId={taskId}",
            arguments = listOf(navArgument("taskId") {
                type = NavType.StringType
                nullable = true
            })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId")
            AddTaskScreen(navController = navController, viewModel = viewModel, taskId = taskId)
        }

        composable(
            route = "details/{taskId}",
            arguments = listOf(navArgument("taskId") { type = NavType.StringType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: return@composable
            DetailsTaskScreen(navController = navController, viewModel = viewModel, taskId = taskId)
        }
    }
}