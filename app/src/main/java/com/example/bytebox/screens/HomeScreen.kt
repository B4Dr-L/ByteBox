package com.example.bytebox.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.bytebox.components.ProductCard
import com.example.bytebox.data.viewmodels.ProductViewModel
import com.example.bytebox.navigation.Screen
import com.example.bytebox.ui.theme.ByteBoxBackGround
import com.example.bytebox.ui.theme.ByteBoxText
import com.example.bytebox.ui.theme.SpaceGroteskFontFamily
import com.example.bytebox.R

@Composable
fun HomeScreen(navController: NavController, viewModel: ProductViewModel) {

    // Charger les produits via l'API au lancement de l'écran
    LaunchedEffect(Unit) {
        viewModel.getProducts()
    }

    val allProducts by viewModel.products.observeAsState(initial = emptyList())

    // Grouper les produits par catégorie pour l'affichage
    val groupedProducts = remember(allProducts) {
        allProducts.groupBy { it.category }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBoxBackGround)
            .padding(horizontal = 20.dp)
    ) {

        // Afficher un message si la liste est vide (chargement ou erreur)
        if (allProducts.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.home_no_products),
                    style = MaterialTheme.typography.headlineSmall,
                    color = ByteBoxText,
                    fontFamily = SpaceGroteskFontFamily,
                    fontWeight = FontWeight.Bold
                )
            }
        } else {
            // Grille de produits avec en-têtes de catégorie
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                groupedProducts.forEach { (category, productsInCategory) ->
                    // En-tête de catégorie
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
                    // Produits de cette catégorie
                    items(items = productsInCategory, key = { it.id }) { product ->
                        ProductCard(
                            product = product,
                            onClick = {
                                navController.navigate(Screen.Detail.route
                                        + "?productId=${product.id}")
                            }
                        )
                    }
                }
            }
        }
    }
}