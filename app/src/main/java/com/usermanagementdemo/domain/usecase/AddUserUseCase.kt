package com.usermanagementdemo.domain.usecase

import com.usermanagementdemo.domain.model.User
import com.usermanagementdemo.domain.repository.UserRepository
import javax.inject.Inject

class AddUserUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(user: User) {
        repository.addPerson(user)
    }
}

