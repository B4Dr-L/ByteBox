package com.example.bytebox.navigation

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome_screen")
    object Login : Screen("login_screen")
    object SignUp : Screen("signup_screen")
    object Home : Screen("home_screen")
    object Cart : Screen("cart_screen")
    object Detail : Screen("detail_screen")
}