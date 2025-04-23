package com.example.manga.presentation.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.manga.presentation.auth.SignInScreen
import com.example.manga.presentation.home.HomeScreen
import com.example.manga.utils.AppRoutes

@Composable
fun MainNavGraph(navController: NavHostController,startDestination: String) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(AppRoutes.SignIn) {
            SignInScreen(navController)
        }
        composable(AppRoutes.Home) {
            HomeScreen()
        }
    }
}
