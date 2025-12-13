package com.example.bytebox.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.bytebox.data.model.Product
import com.example.bytebox.ui.theme.*
import androidx.compose.ui.res.stringResource
import coil.compose.AsyncImage
import com.example.bytebox.R

@Composable
fun ProductCard(product: Product, onClick : () -> Unit) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = ByteBoxBackGround
        )
    ) {
        Column(modifier = Modifier) {
            AsyncImage(
                model = product.imageUrl,
                contentDescription = product.name,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.size(200.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.price_with_currency, product.price),
                style = MaterialTheme.typography.bodyMedium,
                color = ByteBoxText,
                fontFamily = SpaceGroteskFontFamily,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = product.name,
                style = MaterialTheme.typography.bodyLarge,
                color = ByteBoxText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = product.shortdesc,
                style = MaterialTheme.typography.bodyMedium,
                color = ByteBoxLabel,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}