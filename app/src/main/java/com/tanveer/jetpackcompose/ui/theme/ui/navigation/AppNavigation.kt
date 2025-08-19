package com.tanveer.jetpackcompose.ui.theme.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tanveer.jetpackcompose.ui.theme.screens.home.HomeScreen
import com.tanveer.jetpackcompose.ui.theme.screens.login.LoginScreen
import com.tanveer.jetpackcompose.viewmodel.MainViewModel


@Composable
fun AppNavigation(navController: NavHostController) {
    val viewModel: MainViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen(navController, viewModel)
        }
        composable(Screen.Home.route) {
            HomeScreen(viewModel)
        }
    }
}