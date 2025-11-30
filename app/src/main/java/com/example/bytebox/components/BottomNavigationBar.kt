package com.example.bytebox.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.bytebox.data.NavigationItem
import com.example.bytebox.navigation.Screen
import com.example.bytebox.ui.theme.ByteBoxNavBar
import com.example.bytebox.ui.theme.ByteBoxLabel
import com.example.bytebox.ui.theme.ByteBoxText
import androidx.compose.ui.res.stringResource
import com.example.bytebox.R

@Composable
fun BottomNavigationBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val navigationItems = listOf(
        NavigationItem(
            title = stringResource(R.string.nav_products),
            icon = Icons.AutoMirrored.Filled.List,
            route = Screen.Home.route),
        NavigationItem(
            title = stringResource(R.string.nav_cart),
            icon = Icons.Default.ShoppingCart,
            route = Screen.Cart.route)
    )

    NavigationBar(containerColor = ByteBoxNavBar) {
        navigationItems.forEachIndexed {index, item ->

            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    if (currentRoute != item.route) {
                        navController.navigate(item.route)
                    }
                }
                ,
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        tint = if (currentRoute == item.route) ByteBoxText else ByteBoxLabel
                    )
                },
                label = {
                    Text(
                        text = item.title,
                        color = if (currentRoute == item.route) ByteBoxText else ByteBoxLabel,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = ByteBoxNavBar
                )
            )
        }
    }
}