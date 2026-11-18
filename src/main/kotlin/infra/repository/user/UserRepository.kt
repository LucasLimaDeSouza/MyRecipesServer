package com.br.infra.repository.user

import com.br.domain.entity.User
import com.br.utils.Constants
import com.br.utils.ErrorCodes
import com.mongodb.MongoException
import com.mongodb.client.model.Filters
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.toList
import org.bson.types.ObjectId
import org.slf4j.LoggerFactory

class UserRepository(
    mongoDatabase: MongoDatabase,
): UserWriteOnlyRepository, UserReadOnlyRepository {

    private val logger = LoggerFactory.getLogger(UserRepository::class.java) // Rastreamento de erros
    private val userCollection = mongoDatabase.getCollection<User>(collectionName = Constants.COLLECTION_NAME_USERS)

    override suspend fun insertUser(user: User): Boolean {
        try {
            return userCollection.insertOne(user).wasAcknowledged()
        } catch (e: Exception) {
            when (e) {
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
            }
        }

        return false
    }

    override suspend fun findUserById(userId: String): User? {

        try {
            val filter = Filters.eq("_id", ObjectId(userId))
            val result = userCollection.find(filter).firstOrNull()
            return result
        } catch (e: Exception) {
            when (e) {
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
            }
        }
        return null
    }

    override suspend fun findUsersByIds(userIds: List<String>): List<User> {
        try {
            val objectsIds = userIds.map { ObjectId(it) }
            return userCollection.find(Filters.`in`("_id", objectsIds)).toList()
        } catch (e: Exception) {
            when (e) {
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
            }
        }
        return emptyList()
    }

    override suspend fun checkIfUserExists(email: String): Boolean {
        try {
            val count = userCollection.countDocuments(Filters.eq(User::email.name, email))
            return count > 0
        } catch (e: Exception) {
            when (e) {
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
            }
        }
        return false
    }

    override suspend fun checkIfUserExistsReturn(email: String): User? {
        try {
            return userCollection.find(Filters.eq(User::email.name, email)).firstOrNull()

        } catch (e: Exception) {
            when (e) {
                is MongoException -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
                else -> logger.error("${ErrorCodes.DATABASE_ERROR}: ${e.message}", e)
            }
        }
        return null
    }
}