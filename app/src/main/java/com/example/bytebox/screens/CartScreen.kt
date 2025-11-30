package com.example.bytebox.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.bytebox.data.CartItem
import com.example.bytebox.data.CartManager
import com.example.bytebox.ui.theme.*

@Composable
fun CartScreen(navController: NavController) {
    val cartItems = CartManager.items
    val subtotal = CartManager.calculateTotal()
    val shipping = 100.0
    val total = subtotal + shipping

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBoxBackGround)
    ) {
        if (cartItems.isEmpty()) {
            Text(
                text = "Your cart is empty",
                color = ByteBoxLabel,
                fontFamily = SpaceGroteskFontFamily,
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                cartItems.forEach { item ->
                    CartRow(item)
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Spacer(modifier = Modifier.height(8.dp))

                SummaryRow("Subtotal", subtotal)
                Spacer(modifier = Modifier.height(32.dp))
                SummaryRow("Shipping", shipping)
                Spacer(modifier = Modifier.height(32.dp))
                SummaryRow("Total", total)

                Spacer(modifier = Modifier.height(80.dp))
            }

            Button(
                onClick = { /* Checkout Logic */ },
                colors = ButtonDefaults.buttonColors(containerColor = ByteBoxButton),
                shape = MaterialTheme.shapes.extraSmall,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(50.dp)
            ) {
                Text("Checkout", fontFamily = SpaceGroteskFontFamily, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun CartRow(item: CartItem) {
    Row(
        modifier = Modifier.fillMaxWidth().height(80.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Card(
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.size(70.dp)
        ) {
            Image(
                painter = painterResource(id = item.product.imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize().padding(8.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.product.name,
                color = ByteBoxText,
                fontFamily = SpaceGroteskFontFamily,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                FilledIconButton(
                    onClick = { CartManager.removeOne(item.product) },
                    modifier = Modifier.size(24.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(containerColor = ByteBoxNavBar)
                ) {
                    Icon(Icons.Default.Remove, "Remove", tint = ByteBoxLabel, modifier = Modifier.size(14.dp))
                }

                Text(
                    text = "Qty: ${item.quantity}",
                    color = ByteBoxLabel,
                    fontFamily = SpaceGroteskFontFamily,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                FilledIconButton(
                    onClick = { CartManager.addToCart(item.product) },
                    modifier = Modifier.size(24.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(containerColor = ByteBoxNavBar)
                ) {
                    Icon(Icons.Default.Add, "Add", tint = ByteBoxLabel, modifier = Modifier.size(14.dp))
                }
            }
        }
        Text(
            text = String.format("%,.2f",item.product.price * item.quantity) +" DH",
            color = ByteBoxText,
            fontFamily = SpaceGroteskFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
        )
    }
}

@Composable
fun SummaryRow(label: String, amount: Double) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = ByteBoxText, fontFamily = SpaceGroteskFontFamily, fontSize = 16.sp)
        Text(text = String.format("%,.2f", amount) + " DH", color = ByteBoxText, fontFamily = SpaceGroteskFontFamily, fontSize = 16.sp)
    }
}