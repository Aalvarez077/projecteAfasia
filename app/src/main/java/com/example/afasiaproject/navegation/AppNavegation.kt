package com.example.afasiaproject.navegation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.afasiaproject.ui.CategoryScreen
import com.example.afasiaproject.ui.HomeScreen

@Composable
fun AppNavegation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        // Pantalla Principal
        composable("home") {
            HomeScreen(onCategoryClick = { name ->
                navController.navigate("category/$name")
            })
        }

        composable(
            route = "category/{categoryName}",
            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("categoryName") ?: ""

            // Aquí llamamos a la pantalla de categorías pasándole el nombre y el controlador
            // para que pueda seguir navegando si hay subcategorías
            CategoryScreen(
                categoryName = name,
                navController = navController
            )
        }
    }
}
