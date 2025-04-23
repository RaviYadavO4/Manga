package com.example.manga.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.manga.presentation.face.FaceDetectionViewModel
import com.example.manga.presentation.face.FaceDetectorHelper
import com.example.manga.presentation.face.FaceRecognitionScreen
import com.example.manga.presentation.manga.MangaDescriptionScreen
import com.example.manga.presentation.manga.MangaScreen
import com.example.manga.utils.BottomNavItem
import com.google.mediapipe.tasks.vision.core.RunningMode
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen() {
    val navController = rememberNavController()
    val bottomNavItems = listOf(BottomNavItem.Manga, BottomNavItem.Face)
    val context = LocalContext.current

    Scaffold(
        containerColor = Color.Black, // ✅ Black background for scaffold
        bottomBar = {
            NavigationBar(
                containerColor = Color.DarkGray // ✅ Dark nav bar
            ) {
                val currentRoute = currentRoute(navController)
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                item.icon,
                                contentDescription = item.title,
                                tint = Color.White
                            )
                        },
                        label = {
                            Text(item.title, color = Color.White)
                        }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Manga.route,
            modifier = Modifier
                .padding(padding)
                .background(Color.Black) // ✅ Apply black background inside NavHost
        ) {
            composable(BottomNavItem.Manga.route) {
                MangaScreen(navController = navController)
            }

            composable(BottomNavItem.Face.route) {
                val viewModel: FaceDetectionViewModel = koinViewModel()
                val detectorHelper = remember {
                    FaceDetectorHelper(
                        context = context,
                        runningMode = RunningMode.LIVE_STREAM,
                        faceDetectorListener = object : FaceDetectorHelper.DetectorListener {
                            override fun onResults(resultBundle: FaceDetectorHelper.ResultBundle) {
                                val result = resultBundle.results.firstOrNull()
                                val detection = result?.detections()?.firstOrNull()
                                val box = detection?.boundingBox()
                                if (box != null) {
                                    viewModel.updateBox(
                                        box,
                                        resultBundle.inputImageWidth,
                                        resultBundle.inputImageHeight
                                    )
                                }
                            }

                            override fun onError(error: String, errorCode: Int) {
                                // handle error
                            }
                        }
                    )
                }
                FaceRecognitionScreen(viewModel = viewModel, detectorHelper = detectorHelper)
            }

            composable(
                route = "${BottomNavItem.MangaDetail.route}/{title}/{image}/{desc}",
                arguments = listOf(
                    navArgument("title") { type = NavType.StringType },
                    navArgument("image") { type = NavType.StringType },
                    navArgument("desc") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                MangaDescriptionScreen(
                    title = backStackEntry.arguments?.getString("title") ?: "",
                    image = backStackEntry.arguments?.getString("image") ?: "",
                    desc = backStackEntry.arguments?.getString("desc") ?: ""
                )
            }
        }
    }
}

@Composable
fun currentRoute(navController: NavHostController): String? {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    return navBackStackEntry?.destination?.route
}
