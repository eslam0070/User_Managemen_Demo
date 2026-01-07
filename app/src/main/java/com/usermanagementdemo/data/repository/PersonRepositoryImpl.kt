package com.usermanagementdemo.data.repository

import com.usermanagementdemo.data.local.dao.PersonDao
import com.usermanagementdemo.data.local.entity.PersonEntity
import com.usermanagementdemo.domain.model.Person
import com.usermanagementdemo.domain.repository.PersonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PersonRepositoryImpl @Inject constructor(
    private val personDao: PersonDao
) : PersonRepository {

    override fun getAllPersons(): Flow<List<Person>> {
        return personDao.getAllPersons().map { entities ->
            entities.map { entity ->
                Person(
                    id = entity.id,
                    name = entity.name,
                    age = entity.age,
                    jobTitle = entity.jobTitle,
                    gender = entity.gender
                )
            }
        }
    }

    override suspend fun addPerson(person: Person) {
        val entity = PersonEntity(
            id = person.id,
            name = person.name,
            age = person.age,
            jobTitle = person.jobTitle,
            gender = person.gender
        )
        personDao.insertPerson(entity)
    }

    override suspend fun deletePersonById(id: Int) {
        personDao.deletePersonById(id)
    }
}

