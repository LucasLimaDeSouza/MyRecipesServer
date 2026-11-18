package com.br.plugins

import io.ktor.server.application.*
import io.ktor.serialization.gson.*
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation

fun Application.configureSerialization() {
    install(ContentNegotiation) {
        gson {
            gson {
                setLenient() // aceita objetos(JSON) bagunçados
                serializeNulls() // aceita objetos nulls
                setPrettyPrinting() // formata os objetos
            }
        }
    }
}