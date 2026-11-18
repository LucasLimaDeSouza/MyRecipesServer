package com.br.domain.services

import com.br.application.payloads.request.AddUserRequest
import com.br.application.payloads.response.SimpleResponse
import com.br.domain.entity.User
import com.br.domain.services.password.BcryptPasswordService
import com.br.domain.validations.AddValidationUserRequest
import com.br.infra.repository.user.UserReadOnlyRepository
import com.br.infra.repository.user.UserRepository
import com.br.infra.repository.user.UserWriteOnlyRepository
import com.br.utils.Constants
import com.br.utils.ErrorCodes
import com.br.utils.SuccessCodes

class  AddUserService(
    private val bcryptPasswordService: BcryptPasswordService,
    private val addValidationUserRequest: AddValidationUserRequest,
    private val userWriteOnlyRepository: UserWriteOnlyRepository,
    private val userReadOnlyRepository: UserReadOnlyRepository
) {
    suspend fun addUser(addUserRequest: AddUserRequest): SimpleResponse {

        val simpleResponse = addValidationUserRequest.validator(addUserRequest)
        if (!simpleResponse.successful) {
            return simpleResponse
        }

        if (userReadOnlyRepository.checkIfUserExists(addUserRequest.email)) {
            return SimpleResponse(successful = false , message = ErrorCodes.EMAIL_ALREADY_USED.name) // Se ja existe...
        }

        val emailExists = userReadOnlyRepository.checkIfUserExists(addUserRequest.email)
        if (emailExists) {
            return SimpleResponse(
                successful = false,
                message = ErrorCodes.EMAIL_ALREADY_USED.name
            )
        }

        val hashedPassword = bcryptPasswordService.hashedPassword(Constants.COST_FACTOR, addUserRequest.password)

        val user = User(
            name = addUserRequest.name,
            email = addUserRequest.email,
            password = hashedPassword,
            phone = addUserRequest.phone,
        )

        val result = userWriteOnlyRepository.insertUser(user)
        return if (result) {
            SimpleResponse(
                successful = true,
                message = SuccessCodes.REGISTRATION_COMPLETED.name
            )
        } else {
            SimpleResponse(
                successful = false,
                message = ErrorCodes.REGISTRATION_ERROR.name
            )
        }
    }
}