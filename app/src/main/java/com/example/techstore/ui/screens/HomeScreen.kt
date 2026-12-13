package com.example.techstore.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.techstore.model.Product
import com.example.techstore.ui.components.ProductCard

@Composable
fun HomeScreen(
    onOpenProduct: () -> Unit,
    onOpenFavorites: () -> Unit
) {
    val laptop = Product(
        id = 1,
        name = "Ноутбук",
        price = 50000,
        description = "Для работы и учёбы"
    )
    val phone = Product(
        id = 2,
        name = "Смартфон",
        price = 30000,
        description = "Для повседневных задач"
    )
    val headphone = Product(
        id = 3,
        name = "Наушники",
        price = 5000,
        description = "Для повседневных задач"
    )
    Column {
        Text(
            text = "Каталог электроники",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 24.dp)
        )
        Button(
            onClick = onOpenProduct
        ) {
            Text("Открыть товар")
        }
        Button(
            onClick = onOpenFavorites
        ) {
            Text("Избранное")
        }

        ProductCard(
            product = laptop
        )
        ProductCard(
            product = phone
        )
        ProductCard(
            product = headphone
        )
        Text("Каталог товаров")
    }
}