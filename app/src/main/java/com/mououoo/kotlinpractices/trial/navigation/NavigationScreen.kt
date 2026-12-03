package com.mououoo.kotlinpractices.trial.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation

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
    // Group LOGIN
    const val AUTH = "Auth"
    const val LOGIN = "Login"
    const val REGISTER = "Register"

    // Group MAIN
    const val HOME = "Home"
    const val PROFILE = "Profile"
    const val MAIN = "Main"
    const val DETAIL = "Detail/{productId}"

    fun detail(id: Int) = "Detail/$id"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute == Route.HOME || currentRoute == Route.PROFILE


    fun goToTab(route: String) {
        navController.navigate(route) {
            popUpTo(Route.HOME) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == Route.HOME,
                        onClick = {
                            goToTab(Route.HOME)
                        },
                        icon = {
                            Icon(Icons.Default.Home, contentDescription = null)
                        },
                        label = {
                            Text("Home")
                        }
                    )

                    NavigationBarItem(
                        selected = currentRoute == Route.PROFILE,
                        onClick = {
                            goToTab(Route.PROFILE)
                        },
                        icon = {
                            Icon(Icons.Default.People, contentDescription = null)
                        },
                        label = {
                            Text("Profile")
                        }
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Route.AUTH,
            modifier = Modifier.padding(innerPadding)
        ) {

            navigation(
                startDestination = Route.LOGIN,
                route = Route.AUTH
            ) {
                composable(Route.LOGIN) {
                    LoginScreen(
                        onLoginSuccess = {
                            navController.navigate(Route.MAIN) {
                                popUpTo(Route.AUTH) {
                                    inclusive = true
                                }
                            }
                        },
                        onRegister = {
                            navController.navigate(Route.REGISTER)
                        }
                    )
                }
                composable(Route.REGISTER) {
                    RegisterScreen(
                        onRegisterSuccess = {
                            navController.navigate(Route.MAIN) {
                                popUpTo(Route.AUTH) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }
            }

            navigation(
                startDestination = Route.HOME,
                route = Route.MAIN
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

                composable(Route.PROFILE) {
                    ProfileScreen()
                }
            }
        }
    }
}

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onRegister: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Please Login")
        Button(
            onClick = onLoginSuccess
        ) {
            Text("Login")
        }

        Button(
            onClick = onRegister
        ) {
            Text("Register Screen")
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Profile Screen")
    }
}

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Register Screen")
        Button(
            onClick = onRegisterSuccess
        ) {
            Text("Register")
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