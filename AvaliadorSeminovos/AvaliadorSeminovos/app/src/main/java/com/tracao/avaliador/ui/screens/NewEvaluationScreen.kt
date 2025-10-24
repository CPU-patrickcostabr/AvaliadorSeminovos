package com.tracao.avaliador.ui.screens

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.tracao.avaliador.camera.CameraCapture
import com.tracao.avaliador.ocr.PlateOcr
import kotlinx.coroutines.*

@Composable
fun NewEvaluationScreen(nav: NavHostController) {
  val vm: TempVm = hiltViewModel()
  var plate by remember { mutableStateOf("") }
  var model by remember { mutableStateOf("") }
  var year by remember { mutableStateOf("") }
  var usePhotos by remember { mutableStateOf(true) }
  var showCam by remember { mutableStateOf(false) }

  Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
    Text("Nova avaliação", style = MaterialTheme.typography.titleLarge)
    Spacer(Modifier.height(12.dp))
    OutlinedTextField(value = plate, onValueChange = { plate = it.uppercase() }, label = { Text("Placa (OCR ou digitar)") }, trailingIcon = {
      IconButton({ showCam = true }) { Icon(Icons.Default.CameraAlt, null) }
    })
    if (showCam) {
      CameraCapture { bmp ->
        showCam = false
        CoroutineScope(Dispatchers.Main).launch {
          PlateOcr.detectPlate(bmp)?.let { plate = it }
        }
      }
    }
    OutlinedTextField(value = model, onValueChange = { model = it }, label = { Text("Modelo") })
    OutlinedTextField(value = year, onValueChange = { year = it.filter { ch -> ch.isDigit() }.take(4) }, label = { Text("Ano") })
    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
      Checkbox(checked = usePhotos, onCheckedChange = { usePhotos = it })
      Text("Salvar fotos na avaliação")
    }
    Spacer(Modifier.height(12.dp))
    Button(onClick = {
      CoroutineScope(Dispatchers.IO).launch {
        val id = vm.repo.newEvaluation(plate, model, year.toInt(), usePhotos)
        withContext(Dispatchers.Main) { nav.navigate("checklist/$id") }
      }
    }, enabled = plate.isNotBlank() && model.isNotBlank() && year.length == 4) { Text("Avançar para checklist") }
  }
}
