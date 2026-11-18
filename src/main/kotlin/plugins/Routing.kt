package com.br.plugins

import com.br.application.routes.userRoutes
import com.br.domain.services.AddUserService
import io.ktor.server.application.*
import io.ktor.server.routing.routing
import org.koin.ktor.ext.inject

fun Application.configureRouting() {
    val addUserService by inject<AddUserService>()
    routing {
        userRoutes(addUserService)
    }
}