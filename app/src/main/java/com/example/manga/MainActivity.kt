package com.example.manga

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.manga.presentation.auth.AuthViewModel
import com.example.manga.presentation.navigation.MainNavGraph
import com.example.manga.utils.AppRoutes
import org.koin.compose.getKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val authViewModel: AuthViewModel = getKoin().get()


            val startDestination = if (authViewModel.isUserLoggedIn()) {
                AppRoutes.Home
            } else {
                AppRoutes.SignIn
            }
            MainNavGraph(navController = navController,startDestination = startDestination)
        }
    }
}
