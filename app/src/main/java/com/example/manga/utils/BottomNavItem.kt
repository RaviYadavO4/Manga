package com.example.manga.utils


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Face
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val title: String, val icon: ImageVector, val route: String) {
    object Manga : BottomNavItem("Manga", Icons.Default.AccountBox, "manga")
    object Face : BottomNavItem("Face", Icons.Default.Face, "face")
    object MangaDetail : BottomNavItem("Manga Detail", Icons.Default.AccountBox, "manga_detail")

}
