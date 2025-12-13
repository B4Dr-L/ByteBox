package com.example.bytebox

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.bytebox.data.viewmodels.CartViewModel
import com.example.bytebox.navigation.MainScreen
import com.example.bytebox.ui.theme.ByteBoxTheme
import com.example.bytebox.data.viewmodels.ProductViewModel
import com.example.bytebox.data.viewmodels.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val productViewModel = ViewModelProvider(this)[ProductViewModel::class.java]
        val userViewModel = ViewModelProvider(this)[UserViewModel::class.java]
        val cartViewModel = ViewModelProvider(this)[CartViewModel::class.java]
        setContent {
            ByteBoxTheme {
                MainScreen(productViewModel,userViewModel,cartViewModel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ByteBoxTheme {
    }
}