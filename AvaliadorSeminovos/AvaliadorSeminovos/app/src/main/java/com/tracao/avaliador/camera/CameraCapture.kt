package com.tracao.avaliador.camera

import android.graphics.BitmapFactory
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner
import java.io.File

@Composable
fun CameraCapture(onCapture: (android.graphics.Bitmap) -> Unit) {
  val context = LocalContext.current
  val lifecycleOwner = LocalLifecycleOwner.current
  val imageCapture = remember { ImageCapture.Builder().setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY).build() }

  AndroidView(factory = { ctx ->
    val previewView = PreviewView(ctx)
    val preview = Preview.Builder().build().also { it.setSurfaceProvider(previewView.surfaceProvider) }
    val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
    cameraProviderFuture.addListener({
      val cameraProvider = cameraProviderFuture.get()
      cameraProvider.unbindAll()
      cameraProvider.bindToLifecycle(lifecycleOwner, CameraSelector.DEFAULT_BACK_CAMERA, preview, imageCapture)
    }, ContextCompat.getMainExecutor(ctx))
    previewView
  })

  FloatingActionButton(onClick = {
    val out = File.createTempFile("cap", ".jpg", context.cacheDir)
    val output = ImageCapture.OutputFileOptions.Builder(out).build()
    imageCapture.takePicture(output, ContextCompat.getMainExecutor(context), object: ImageCapture.OnImageSavedCallback {
      override fun onError(exc: ImageCaptureException) {}
      override fun onImageSaved(outputFileResults: ImageCapture.OutputFileResults) {
        val bmp = BitmapFactory.decodeFile(out.absolutePath)
        onCapture(bmp)
      }
    })
  }) { Icon(Icons.Filled.CameraAlt, contentDescription = null) }
}
