package com.example.bytebox.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.bytebox.ui.theme.ByteBoxBackGround
import com.example.bytebox.ui.theme.ByteBoxText
import com.example.bytebox.ui.theme.SpaceGroteskFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    title: String,
    goBackArrow: Boolean = false,
    navController: NavController
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                color = ByteBoxText,
                style = MaterialTheme.typography.titleLarge,
                fontFamily = SpaceGroteskFontFamily,
                )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = ByteBoxBackGround
        ),
        navigationIcon = {
            if (goBackArrow) {
                IconButton(onClick = {
                    navController.navigateUp()
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = ByteBoxText
                    )
                }
            }
        }
    )
}