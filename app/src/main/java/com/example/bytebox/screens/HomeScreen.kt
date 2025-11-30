package com.example.bytebox.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.bytebox.components.ProductCard
import com.example.bytebox.data.ProductDataSource
import com.example.bytebox.navigation.Screen
import com.example.bytebox.ui.theme.ByteBoxBackGround
import com.example.bytebox.ui.theme.ByteBoxText
import com.example.bytebox.ui.theme.SpaceGroteskFontFamily


@Composable
fun HomeScreen(navController: NavController) {
    val allProducts = remember { ProductDataSource().loadProducts() }
    val groupedProducts = remember(allProducts) {
        allProducts.groupBy { it.category }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBoxBackGround)
            .padding(horizontal = 20.dp)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            groupedProducts.forEach { (category, productsInCategory) ->

                item(span = { GridItemSpan(2) }) {
                    Text(
                        text = category,
                        style = MaterialTheme.typography.titleLarge,
                        color = ByteBoxText,
                        fontFamily = SpaceGroteskFontFamily,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                items(items=productsInCategory,key = {it.id}) { product ->
                    ProductCard(
                        product = product,
                        onClick = {
                            navController.navigate(Screen.Detail.route+"?productId=${product.id}")

                        }
                    )
                }
            }
        }
    }
}