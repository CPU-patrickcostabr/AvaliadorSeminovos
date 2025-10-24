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
import com.tracao.avaliador.data.entity.SupplierEntity
import kotlinx.coroutines.launch

@Composable
fun SupplierCatalogScreen(nav: NavHostController) {
  val vm: TempVm = hiltViewModel()
  val list by vm.repo.suppliers().collectAsState(initial = emptyList())
  var name by remember { mutableStateOf("") }
  var phone by remember { mutableStateOf("") }
  val scope = rememberCoroutineScope()

  Column(Modifier.padding(16.dp)) {
    Text("Fornecedores (opcional por item)", style = MaterialTheme.typography.titleLarge)
    OutlinedTextField(name, {name=it}, label={Text("Nome")})
    OutlinedTextField(phone, {phone=it}, label={Text("Telefone")})
    Button(onClick={ scope.launch { vm.repo.saveSupplier(SupplierEntity(name=name, phone=phone)) } }, enabled=name.isNotBlank()) { Text("Salvar") }
    Divider(Modifier.padding(vertical=12.dp))
    LazyColumn {
      items(list) { s ->
        ListItem(headlineContent={ Text(s.name) }, supportingContent={ Text(s.phone ?: "") })
        Divider()
      }
    }
  }
}
