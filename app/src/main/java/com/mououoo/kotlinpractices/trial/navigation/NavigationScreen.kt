package com.mououoo.kotlinpractices.trial.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

data class Product(
    val id: Int,
    val name: String
)

val product = listOf(
    Product(1, "Coffee"),
    Product(2, "Tea"),
    Product(3, "Milk")
)

object Route {
    const val HOME = "Home"
    const val DETAIL = "Detail/{productId}"

    fun detail(id: Int) = "Detail/$id"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.HOME
    ) {
        composable(
            route = Route.HOME
        ) {
            HomeScreen(
                onProductClick = { id ->
                    navController.navigate(Route.detail(id))
                }
            )
        }

        composable(
            route = Route.DETAIL,
            arguments = listOf(navArgument("productId") {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("productId") ?: 0
            DetailScreen(
                productId = id,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
fun HomeScreen(
    onProductClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        items(product) { product ->
            Text(
                text = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onProductClick(product.id)
                    }
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun DetailScreen(
    productId: Int,
    onBack: () -> Unit
) {
    val product = product.find {
        it.id == productId
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Product: ${product?.name ?: "Product Not Found"}")

        Button(onClick = onBack) {
            Text("Back to Home Screen")
        }
    }
}