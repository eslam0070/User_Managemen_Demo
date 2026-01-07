package com.usermanagementdemo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.usermanagementdemo.presentation.add.AddScreen
import com.usermanagementdemo.presentation.home.HomeScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(
                onAddClick = {
                    navController.navigate(Screen.Add.route)
                }
            )
        }

        composable(route = Screen.Add.route) {
            AddScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

