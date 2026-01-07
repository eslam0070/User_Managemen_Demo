package com.usermanagementdemo.presentation.navigation


sealed class Screen(val route: String) {
    data object Add : Screen("add")
    data object Home : Screen("home")
}