package com.usermanagementdemo.domain.repository

import com.usermanagementdemo.domain.model.Person
import kotlinx.coroutines.flow.Flow

interface PersonRepository {
    fun getAllPersons(): Flow<List<Person>>
    suspend fun addPerson(person: Person)
    suspend fun deletePersonById(id: Int)
}

