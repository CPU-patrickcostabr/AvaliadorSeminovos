package com.tracao.avaliador.ocr

import android.graphics.Bitmap
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

object PlateOcr {
  private val client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
  private val plateRegex = Regex("^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$|^[A-Z]{3}-?[0-9]{4}$")

  suspend fun detectPlate(bitmap: Bitmap): String? = suspendCancellableCoroutine { cont ->
    val input = InputImage.fromBitmap(bitmap, 0)
    client.process(input)
      .addOnSuccessListener { result ->
        val best = result.textBlocks.flatMap { it.lines }.map { it.text }
          .map { it.uppercase().replace(" ", "").replace("-", "-") }
          .firstOrNull { plateRegex.matches(it) }
        cont.resume(best)
      }
      .addOnFailureListener { cont.resume(null) }
  }
}
