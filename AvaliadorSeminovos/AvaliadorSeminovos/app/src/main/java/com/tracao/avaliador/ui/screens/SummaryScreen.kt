package com.tracao.avaliador.ui.screens

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.core.content.FileProvider
import android.content.Intent
import com.tracao.avaliador.pdf.PdfExporter
import kotlinx.coroutines.*

@Composable
fun SummaryScreen(nav: NavHostController, evalId: Long) {
  val vm: TempVm = hiltViewModel()
  val items by vm.repo.evaluationItems(evalId).collectAsState(initial = emptyList())
  val total = items.filter { it.selected }.sumOf { it.qty * it.unitCost }
  val ctx = androidx.compose.ui.platform.LocalContext.current

  Scaffold(bottomBar = {
    Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
      Text("TOTAL: R$ %,.2f".format(total), style=MaterialTheme.typography.titleLarge)
      Button(onClick={
        CoroutineScope(Dispatchers.IO).launch {
          val eval = vm.repo.evaluations().first().first { it.id == evalId }
          val pdf = PdfExporter.export(ctx, eval, items)
          withContext(Dispatchers.Main){
            val uri = FileProvider.getUriForFile(ctx, "com.tracao.avaliador.fileprovider", pdf)
            val share = Intent(Intent.ACTION_SEND).apply {
              type = "application/pdf"; putExtra(Intent.EXTRA_STREAM, uri); addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            ctx.startActivity(Intent.createChooser(share, "Compartilhar avaliação"))
          }
        }
      }) { Text("Exportar PDF") }
    }
  }) { pad ->
    LazyColumn(Modifier.padding(pad).padding(12.dp)) {
      items(items) { itn ->
        ListItem(
          headlineContent={ Text(itn.name) },
          supportingContent={ Text("x%s %s @ R$ %,.2f = R$ %,.2f".format(itn.qty, itn.unit, itn.unitCost, itn.qty*itn.unitCost)) }
        )
        Divider()
      }
    }
  }
}
