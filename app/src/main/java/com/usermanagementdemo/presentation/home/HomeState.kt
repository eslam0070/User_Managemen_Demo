package com.usermanagementdemo.presentation.home
import com.usermanagementdemo.domain.model.Person



data class HomeState(
    val isLoading: Boolean = false,
    val persons: List<Person> = emptyList(),
)

