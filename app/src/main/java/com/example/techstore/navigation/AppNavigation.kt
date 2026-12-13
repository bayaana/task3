package com.example.techstore.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.techstore.ui.screens.FavoritesScreen
import com.example.techstore.ui.screens.HomeScreen
import com.example.techstore.ui.screens.ProductScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home
    ) {
        composable<Home> {
            HomeScreen(
                onOpenProduct = {
                    navController.navigate(Product)
                },
                onOpenFavorites = {
                    navController.navigate(Favorites)
                }
            )
        }
        composable<Product> {
            ProductScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable<Favorites> {
            FavoritesScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}