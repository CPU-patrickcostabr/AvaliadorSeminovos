package com.tracao.avaliador.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import com.tracao.avaliador.server.LocalServer
import com.tracao.avaliador.ui.navigation.AppNav

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
  @Inject lateinit var server: LocalServer
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    // server.start(8080) // opcional
    setContent { MaterialTheme { AppNav() } }
  }
}
