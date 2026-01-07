package com.usermanagementdemo.domain.repository

import com.usermanagementdemo.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getAllPersons(): Flow<List<User>>
    suspend fun addPerson(user: User)
    suspend fun deletePersonById(id: Int)
}

