package com.usermanagementdemo.domain.usecase

import com.usermanagementdemo.domain.model.User
import com.usermanagementdemo.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke(): Flow<List<User>> {
        return repository.getAllPersons()
    }
}

