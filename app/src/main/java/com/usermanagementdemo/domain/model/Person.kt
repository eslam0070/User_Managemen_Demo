package com.usermanagementdemo.domain.model


data class Person(
    val gender: String,
    val jobTitle: String,
    val age: Int,
    val name: String,
    val id: Int = 0
)
