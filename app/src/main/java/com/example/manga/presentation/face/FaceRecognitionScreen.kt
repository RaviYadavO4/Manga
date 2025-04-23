package com.example.manga.presentation.face

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.manga.presentation.face.camera.CameraPreview
import com.example.manga.utils.getReferenceBox
import com.example.manga.utils.isInside



@Composable
fun FaceRecognitionScreen(
    viewModel: FaceDetectionViewModel,
    detectorHelper: FaceDetectorHelper
) {
    val context = LocalContext.current
    val permissionState = remember { mutableStateOf(false) }

    // Camera permission launcher
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        permissionState.value = isGranted
    }

    // Check and request camera permission on first load
    LaunchedEffect(Unit) {
        val isGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
        if (!isGranted) {
            launcher.launch(Manifest.permission.CAMERA)
        } else {
            permissionState.value = true
        }
    }

    if (permissionState.value) {
        val lifecycleOwner = LocalLifecycleOwner.current
        val faceBox by viewModel.faceBox
        val imageSize by viewModel.imageSize

        Box(modifier = Modifier.fillMaxSize()) {
            CameraPreview(
                lifecycleOwner = lifecycleOwner,
                detectorHelper = detectorHelper
            )

            if (imageSize.first > 0 && imageSize.second > 0) {
                val referenceBox = getReferenceBox(imageSize.first, imageSize.second)

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val scaleX = size.width / imageSize.first
                    val scaleY = size.height / imageSize.second

                    faceBox?.let {
                        drawRect(
                            color = if (faceBox!!.isInside(referenceBox)) Color.Green else Color.Red,
                            topLeft = Offset(it.left * scaleX, it.top * scaleY),
                            size = Size(it.width() * scaleX, it.height() * scaleY),
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4.dp.toPx())
                        )
                    }
                }
            }
        }
    } else {
        // Show message while waiting or if permission denied
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Camera permission required", color = Color.White)
        }
    }
}



