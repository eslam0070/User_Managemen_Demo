package com.usermanagementdemo.presentation.add


data class AddState(
    val errorMessage: String? = null,
    val isSuccess: Boolean = false,
    val isLoading: Boolean = false,
    val gender: String = "Male",
    val jobTitle: String = "",
    val age: Int = 18,
    val name: String = "",
)
