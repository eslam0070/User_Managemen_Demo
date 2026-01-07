package com.usermanagementdemo.domain.usecase

import com.usermanagementdemo.domain.model.Person
import com.usermanagementdemo.domain.repository.PersonRepository
import javax.inject.Inject

class AddPersonUseCase @Inject constructor(
    private val repository: PersonRepository
) {
    suspend operator fun invoke(person: Person) {
        repository.addPerson(person)
    }
}

