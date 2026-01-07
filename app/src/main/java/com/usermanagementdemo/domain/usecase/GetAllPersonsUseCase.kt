package com.usermanagementdemo.domain.usecase

import com.usermanagementdemo.domain.model.Person
import com.usermanagementdemo.domain.repository.PersonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllPersonsUseCase @Inject constructor(
    private val repository: PersonRepository
) {
    operator fun invoke(): Flow<List<Person>> {
        return repository.getAllPersons()
    }
}

