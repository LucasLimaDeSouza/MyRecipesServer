package com.br.di

import com.br.domain.services.AddUserService
import com.br.domain.services.password.BcryptPasswordService
import com.br.domain.validations.AddValidationUserRequest
import com.br.domain.validations.AddValidationUserRequestImpl
import com.br.infra.repository.user.UserReadOnlyRepository
import com.br.infra.repository.user.UserRepository
import com.br.infra.repository.user.UserWriteOnlyRepository
import com.br.utils.Constants.MONGODB_URI_LOCAL
import com.br.utils.Constants.DATABASE_NAME
import com.mongodb.kotlin.client.coroutine.MongoClient
import org.koin.dsl.module

object ValidationModule {
    val module = module {
        single<AddValidationUserRequest> { AddValidationUserRequestImpl() }
    }
}