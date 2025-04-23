package com.example.manga.presentation.face


import android.graphics.RectF
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class FaceDetectionViewModel : ViewModel() {
    val faceBox = mutableStateOf<RectF?>(null)
    val imageSize = mutableStateOf(Pair(0, 0))

    fun updateBox(box: RectF?, width: Int, height: Int) {
        faceBox.value = box
        imageSize.value = Pair(width, height)
    }
}

