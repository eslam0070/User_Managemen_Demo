package com.usermanagementdemo.presentation.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.usermanagementdemo.domain.model.Person
import com.usermanagementdemo.domain.usecase.AddPersonUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddViewModel @Inject constructor(
    private val addPersonUseCase: AddPersonUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AddState())
    val state: StateFlow<AddState> = _state.asStateFlow()

    fun onNameChange(name: String) {
        _state.value = _state.value.copy(name = name)
    }

    fun onAgeChange(age: Int) {
        _state.value = _state.value.copy(age = age)
    }

    fun onJobTitleChange(jobTitle: String) {
        _state.value = _state.value.copy(jobTitle = jobTitle)
    }

    fun onGenderChange(gender: String) {
        _state.value = _state.value.copy(gender = gender)
    }

    fun addPerson() {
        val currentState = _state.value

        // Validation
        if (currentState.name.isBlank()) {
            _state.value = _state.value.copy(errorMessage = "Name is required")
            return
        }
        if (currentState.jobTitle.isBlank()) {
            _state.value = _state.value.copy(errorMessage = "Job Title is required")
            return
        }

        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, errorMessage = null)
            try {
                val person = Person(
                    name = currentState.name,
                    age = currentState.age,
                    jobTitle = currentState.jobTitle,
                    gender = currentState.gender
                )
                addPersonUseCase(person)
                _state.value = _state.value.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "An error occurred"
                )
            }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(errorMessage = null)
    }
}

