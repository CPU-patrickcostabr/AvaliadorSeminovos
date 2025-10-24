package com.tracao.avaliador.server

import com.tracao.avaliador.data.repo.Repository
import dagger.hilt.android.scopes.ActivityRetainedScoped
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.plugins.contentnegotiation.*
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.first

@Singleton
class LocalServer @Inject constructor(private val repo: Repository) {
  private var server: NettyApplicationEngine? = null

  fun start(port: Int = 8080) {
    if (server != null) return
    server = embeddedServer(Netty, port = port) {
      install(ContentNegotiation) { json() }
      routing {
        get("/health") { call.respond(mapOf("ok" to true)) }
        get("/evaluations") { call.respond(repo.evaluations().first()) }
        get("/evaluations/{id}/items") {
          val id = call.parameters["id"]!!.toLong()
          call.respond(repo.evaluationItems(id).first())
        }
      }
    }.start(false)
  }

  fun stop() { server?.stop(); server = null }
}
