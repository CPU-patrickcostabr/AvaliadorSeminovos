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
import com.tracao.avaliador.data.entity.ItemEntity
import kotlinx.coroutines.launch

@Composable
fun ItemCatalogScreen(nav: NavHostController) {
  val vm: TempVm = hiltViewModel()
  val items by vm.repo.items().collectAsState(initial = emptyList())
  var name by remember { mutableStateOf("") }
  var cost by remember { mutableStateOf("") }
  var qty by remember { mutableStateOf("1") }
  var unit by remember { mutableStateOf("un") }
  val scope = rememberCoroutineScope()

  Column(Modifier.padding(16.dp)) {
    Text("Catálogo de Itens (preços pré-programados)", style = MaterialTheme.typography.titleLarge)
    OutlinedTextField(name, {name=it}, label={Text("Nome do item")})
    OutlinedTextField(cost, {cost=it.replace(",",".")}, label={Text("Custo unitário (R$)")})
    OutlinedTextField(qty, {qty=it.filter{ch->ch.isDigit()||ch=='.'}}, label={Text("Qtd padrão")})
    OutlinedTextField(unit, {unit=it}, label={Text("Unidade")})
    Button(onClick={
      scope.launch {
        vm.repo.saveItem(ItemEntity(name=name, defaultCost=cost.toDoubleOrNull()?:0.0, defaultQty=qty.toDoubleOrNull()?:1.0, unit=unit))
      }
    }, enabled = name.isNotBlank()) { Text("Salvar/Atualizar") }

    Divider(Modifier.padding(vertical=12.dp))
    LazyColumn {
      items(items) { i ->
        ListItem(
          headlineContent={ Text(i.name) },
          supportingContent={ Text("R$ %,.2f • %s %s".format(i.defaultCost, i.defaultQty, i.unit)) }
        )
        Divider()
      }
    }
  }
}
