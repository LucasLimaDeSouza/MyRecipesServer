package com.br.application.routes

import com.br.application.payloads.request.AddUserRequest
import com.br.domain.entity.User
import com.br.domain.services.AddUserService
import com.br.utils.Constants
import com.br.utils.ErrorCodes
import io.ktor.client.plugins.*
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutes(
    addUserService: AddUserService
) {
    route(Constants.USER_ROUTE) {
        userCreate(addUserService)
    }
}

fun Route.userCreate(addUserService: AddUserService) {
    post("/register") {
        try {
            val request = call.receive<AddUserRequest>()
            if (request != null) {
                val simpleResponse = addUserService.addUser(request)
                if (simpleResponse != null) {
                    call.respond(HttpStatusCode.Created, simpleResponse)
                } else {
                    call.respond(HttpStatusCode.BadRequest, simpleResponse)
                }
            } else {
                call.respond(HttpStatusCode.BadRequest, ErrorCodes.UNKNOWN_ERROR.message)
            }
        } catch (e: ServerResponseException) {
            application.log.error(e.message)
            call.respond(HttpStatusCode.BadRequest)
        }
    }
}