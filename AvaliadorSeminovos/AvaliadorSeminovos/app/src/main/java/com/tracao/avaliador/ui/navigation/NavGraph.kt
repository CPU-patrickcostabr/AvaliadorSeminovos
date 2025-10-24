package com.tracao.avaliador.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tracao.avaliador.ui.screens.*

sealed class Route(val r: String) {
  data object Home: Route("home")
  data object NewEval: Route("newEval")
  data object Checklist: Route("checklist/{evalId}")
  data object Summary: Route("summary/{evalId}")
  data object Items: Route("items")
  data object Suppliers: Route("suppliers")
}

@Composable
fun AppNav() {
  val nav = rememberNavController()
  NavHost(nav, startDestination = Route.Home.r) {
    composable(Route.Home.r) { HomeScreen(nav) }
    composable(Route.NewEval.r) { NewEvaluationScreen(nav) }
    composable(Route.Items.r) { ItemCatalogScreen(nav) }
    composable(Route.Suppliers.r) { SupplierCatalogScreen(nav) }
    composable("checklist/{evalId}") { backStackEntry ->
      val id = backStackEntry.arguments?.getString("evalId")!!.toLong()
      ChecklistScreen(nav, id)
    }
    composable("summary/{evalId}") { b ->
      val id = b.arguments?.getString("evalId")!!.toLong()
      SummaryScreen(nav, id)
    }
  }
}
