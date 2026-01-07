package com.usermanagementdemo.data.repository

import com.usermanagementdemo.data.local.dao.UserDao
import com.usermanagementdemo.data.local.entity.UserEntity
import com.usermanagementdemo.domain.model.User
import com.usermanagementdemo.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {

    override fun getAllPersons(): Flow<List<User>> {
        return userDao.getAllPersons().map { entities ->
            entities.map { entity ->
                User(
                    id = entity.id,
                    name = entity.name,
                    age = entity.age,
                    jobTitle = entity.jobTitle,
                    gender = entity.gender
                )
            }
        }
    }

    override suspend fun addPerson(user: User) {
        val entity = UserEntity(
            id = user.id,
            name = user.name,
            age = user.age,
            jobTitle = user.jobTitle,
            gender = user.gender
        )
        userDao.insertPerson(entity)
    }

    override suspend fun deletePersonById(id: Int) {
        userDao.deletePersonById(id)
    }
}

