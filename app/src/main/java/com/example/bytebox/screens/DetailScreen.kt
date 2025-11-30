package com.example.bytebox.screens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.bytebox.data.CartManager
import com.example.bytebox.data.ProductDataSource
import com.example.bytebox.navigation.Screen
import com.example.bytebox.ui.theme.*
import androidx.compose.ui.res.stringResource
import com.example.bytebox.R

@Composable
fun DetailScreen(navController: NavController, productId: Int) {
    Log.d("DetailScreen" , "${productId}")
    val product = remember(productId) {
        ProductDataSource().loadProductById(productId)
    }

    if (product != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ByteBoxBackGround)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 80.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.headlineSmall,
                        color = ByteBoxText,
                        fontFamily = SpaceGroteskFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = product.imageRes),
                        contentDescription = product.name,
                        modifier = Modifier.size(300.dp),
                        contentScale = ContentScale.FillWidth,
                    )
                }

                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = product.category.uppercase(),
                        style = MaterialTheme.typography.labelLarge,
                        color = ByteBoxLabel,
                        fontFamily = SpaceGroteskFontFamily,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.price_with_currency, product.price),
                            style = MaterialTheme.typography.titleLarge,
                            color = ByteBoxText,
                            fontFamily = SpaceGroteskFontFamily,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = if (product.inStock) stringResource(R.string.stock_in_stock) else stringResource(R.string.stock_unavailable),
                            style = MaterialTheme.typography.titleLarge,
                            color = if (product.inStock) ByteBoxButton else Color.Red,
                            fontFamily = SpaceGroteskFontFamily,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = stringResource(R.string.detail_description_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = ByteBoxText,
                        fontFamily = SpaceGroteskFontFamily,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = product.description ?: stringResource(R.string.detail_no_description),
                        style = MaterialTheme.typography.bodyLarge,
                        color = ByteBoxText,
                        fontFamily = SpaceGroteskFontFamily,
                        fontWeight = FontWeight.Normal,
                        lineHeight = 24.sp
                    )
                }
            }
            if(product.inStock){
                Button(
                    onClick = {
                        CartManager.addToCart(product)
                        navController.navigate(Screen.Cart.route)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ByteBoxButton),
                    shape = MaterialTheme.shapes.extraSmall,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(50.dp)
                ) {
                    Text(
                        text = stringResource(R.string.detail_add_to_cart),
                        fontFamily = SpaceGroteskFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color.White
                    )
                }
            }
        }
    } else {
        Box(
            modifier = Modifier.fillMaxSize().background(ByteBoxBackGround),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.detail_product_not_found),
                color = ByteBoxText,
                style = MaterialTheme.typography.headlineLarge,
                fontFamily = SpaceGroteskFontFamily,
                fontWeight = FontWeight.Bold
            )
        }
    }
}