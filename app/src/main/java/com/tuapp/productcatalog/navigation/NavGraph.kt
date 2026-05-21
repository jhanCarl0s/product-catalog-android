package com.tuapp.productcatalog.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tuapp.productcatalog.presentation.detail.DetailScreen
import com.tuapp.productcatalog.presentation.products.ProductsScreen

sealed class Screen(val route: String) {
    object Products : Screen("products")
    object Detail : Screen("detail/{productId}") {
        fun createRoute(productId: Int) = "detail/$productId"
    }
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Products.route
    ) {
        composable(Screen.Products.route) {
            ProductsScreen(
                onProductClick = { productId ->
                    navController.navigate(Screen.Detail.createRoute(productId))
                }
            )
        }
        composable(Screen.Detail.route) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull() ?: return@composable
            DetailScreen(
                productId = productId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}