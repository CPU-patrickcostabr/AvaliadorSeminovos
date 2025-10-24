package com.tracao.avaliador.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.tracao.avaliador.data.repo.Repository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import androidx.lifecycle.ViewModel
import java.util.*

@HiltViewModel
class TempVm @Inject constructor(val repo: Repository) : ViewModel()

@Composable
fun HomeScreen(nav: NavHostController) {
  val vm: TempVm = hiltViewModel()
  val evals by vm.repo.evaluations().collectAsState(initial = emptyList())

  Scaffold(
    floatingActionButton = { FloatingActionButton({ nav.navigate("newEval") }) { Text("+") } }
  ) { pad ->
    LazyColumn(Modifier.padding(pad)) {
      items(evals) { e ->
        ListItem(
          headlineContent = { Text("${e.plate} — ${e.model}/${e.year}") },
          supportingContent = { Text("Total R$ %,.2f  •  %s".format(e.total, Date.from(e.createdAt))) },
          modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
        )
        Divider()
      }
    }
  }
}
