package com.example.bytebox

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.bytebox.components.TopBar
import com.example.bytebox.navigation.MainScreen
import com.example.bytebox.ui.theme.ByteBoxTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ByteBoxTheme {
                test()
            }
        }
    }
}

@Composable
fun test() {
    //val navController = rememberNavController()
    MainScreen()
    //DetailScreen(navController,1)
    //TopBar("Products", true,navController)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ByteBoxTheme {
        test()
    }
}