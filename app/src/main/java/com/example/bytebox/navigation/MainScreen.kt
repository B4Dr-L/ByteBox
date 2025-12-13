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
import com.example.bytebox.data.viewmodels.CartViewModel
import com.example.bytebox.data.viewmodels.ProductViewModel
import com.example.bytebox.data.viewmodels.UserViewModel
import androidx.compose.ui.res.stringResource
import com.example.bytebox.R

@Composable
fun MainScreen(
    productViewModel: ProductViewModel,
    userViewModel: UserViewModel,
    cartViewModel: CartViewModel
) {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val topBarTitle = when {
        currentRoute == Screen.Home.route -> stringResource(R.string.title_products)
        currentRoute == Screen.Cart.route -> stringResource(R.string.title_cart)
        currentRoute?.startsWith(Screen.Detail.route) == true -> stringResource(R.string.title_details)
        else -> stringResource(R.string.app_name)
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
                LoginScreen(navController, userViewModel)
            }
            composable(Screen.SignUp.route) {
                SignUpScreen(navController, userViewModel)
            }

            composable(Screen.Home.route) {
                HomeScreen(navController, productViewModel)
            }

            composable(Screen.Cart.route) {
                CartScreen(navController, cartViewModel)
            }

            composable(
                Screen.Detail.route + "?productId={productId}",
                arguments = listOf (
                    navArgument ("productId") {
                        type = NavType.IntType
                        defaultValue = -1
                    }
                )
            ) { backStackEntry ->
                DetailScreen(
                    navController,
                    backStackEntry.arguments?.getInt("productId") ?: -1,
                    productViewModel,
                    cartViewModel
                )
            }
        }
    }
}