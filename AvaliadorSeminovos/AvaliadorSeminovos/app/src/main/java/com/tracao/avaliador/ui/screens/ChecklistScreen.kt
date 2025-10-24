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
import kotlinx.coroutines.launch

@Composable
fun ChecklistScreen(nav: NavHostController, evalId: Long) {
  val vm: TempVm = hiltViewModel()
  val items by vm.repo.items().collectAsState(initial = emptyList())
  var filter by remember { mutableStateOf("") }
  val scope = rememberCoroutineScope()

  Column(Modifier.padding(16.dp)) {
    Text("Checklist — selecione e ajuste os itens", style = MaterialTheme.typography.titleLarge)
    OutlinedTextField(filter, {filter=it}, label={Text("Filtrar itens (ex.: funilaria)")})
    Spacer(Modifier.height(8.dp))
    LazyColumn(Modifier.weight(1f, fill = false)) {
      items(items.filter { it.name.contains(filter, true) }) { base ->
        var selected by remember { mutableStateOf(true) }
        var qty by remember { mutableStateOf(base.defaultQty.toString()) }
        var note by remember { mutableStateOf("") }
        Card(Modifier.padding(vertical=6.dp)) {
          Column(Modifier.padding(12.dp)) {
            Row(modifier=Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Row { Checkbox(selected, onCheckedChange={ selected = it }); Text(base.name) }
              Text("R$ %,.2f / %s".format(base.defaultCost, base.unit))
            }
            OutlinedTextField(qty, { qty = it.filter { ch-> ch.isDigit() || ch=='.' } }, label={Text("Quantidade")})
            OutlinedTextField(note, { note = it }, label={Text("Condição/observação")})
            Button(onClick={
              scope.launch {
                vm.repo.addEvaluationItem(evalId, base, qty.toDoubleOrNull()?:base.defaultQty, note.ifBlank{null}, null)
              }
            }) { Text("Adicionar") }
          }
        }
      }
    }
    Button(onClick={ nav.navigate("summary/$evalId") }) { Text("Resumo e Total") }
  }
}
