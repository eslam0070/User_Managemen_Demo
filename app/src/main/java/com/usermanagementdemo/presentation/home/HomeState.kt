package com.usermanagementdemo.presentation.home
import com.usermanagementdemo.domain.model.User



data class HomeState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
)

