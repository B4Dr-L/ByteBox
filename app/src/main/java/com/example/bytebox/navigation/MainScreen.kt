package com.example.bytebox.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bytebox.components.BottomNavigationBar
import com.example.bytebox.components.TopBar
import com.example.bytebox.screens.CartScreen
import com.example.bytebox.screens.DetailScreen
import com.example.bytebox.screens.HomeScreen
import com.example.bytebox.screens.LoginScreen
import com.example.bytebox.screens.SignUpScreen
import com.example.bytebox.screens.WelcomeScreen
import com.example.bytebox.ui.theme.ByteBoxBackGround
import com.example.bytebox.viewmodel.MainViewModel

@Composable
fun MainScreen(viewModel: MainViewModel) {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val topBarTitle = when {
        currentRoute == Screen.Home.route -> "Products"
        currentRoute == Screen.Cart.route -> "Cart"
        currentRoute?.startsWith(Screen.Detail.route) == true -> "Details"
        else -> "ByteBox"
    }
    val topBarShowBackArrow = currentRoute == Screen.SignUp.route ||
            currentRoute?.startsWith(Screen.Detail.route) == true


    Scaffold(
        containerColor = ByteBoxBackGround,
        topBar = { TopBar(topBarTitle,topBarShowBackArrow,navController) },
        bottomBar = {
            if (currentRoute in listOf(Screen.Home.route, Screen.Cart.route)) {
                BottomNavigationBar(navController)
           }
        }

    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Welcome.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Welcome.route) {
                WelcomeScreen(navController)
            }
            composable(Screen.Login.route) {
                LoginScreen(navController)
            }
            composable(Screen.SignUp.route) {
                SignUpScreen(navController)
            }

            composable(Screen.Home.route) {
                HomeScreen(navController,viewModel)
            }

            composable(Screen.Cart.route) {
                CartScreen(navController)
            }

            composable(
                Screen.Detail.route + "?productId={productId}",
                arguments = listOf (
                    navArgument ("productId") {
                        type = NavType.IntType
                        defaultValue = -1
                    }
                )
            ) {
                DetailScreen(navController, it.arguments?.getInt("productId") ?: -1,viewModel)
            }
        }
    }
}
