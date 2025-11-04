package com.example.marketduoc.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.marketduoc.ui.screens.AgregarArticuloScreen // <-- Importado
import com.example.marketduoc.ui.screens.HomeScreen
import com.example.marketduoc.ui.screens.LoginScreen
import com.example.marketduoc.ui.screens.RegistroScreen
import com.example.marketduoc.viewmodel.ArticuloViewModel

@Composable
fun AppNavigation(
    articuloViewModel: ArticuloViewModel,
    innerPadding: PaddingValues
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = Modifier.padding(innerPadding)
    ) {

        composable(route = "login") {
            LoginScreen(
                onLoginExitoso = {
                    navController.navigate("home") { popUpTo("login") { inclusive = true } }
                },
                onNavigateToRegistro = {
                    navController.navigate("registro")
                }
            )
        }

        composable(route = "registro") {
            RegistroScreen(
                onRegistroExitoso = {
                    navController.navigate("home") { popUpTo("login") { inclusive = true } }
                },
                onNavigateBackToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // --- Ruta Home (Ahora correcta) ---
        composable(route = "home") {
            HomeScreen(
                articuloViewModel = articuloViewModel,
                // Conecta el botón '+' a la nueva ruta
                onNavigateToAgregarArticulo = {
                    navController.navigate("agregar_articulo")
                }
            )
        }

        // --- NUEVA RUTA para Agregar Artículo ---
        composable(route = "agregar_articulo") {
            AgregarArticuloScreen(
                articuloViewModel = articuloViewModel, // Le pasamos el mismo VM
                // Acción para el botón de flecha atrás
                onNavigateBack = {
                    navController.popBackStack() // Vuelve a HomeScreen
                }
            )
        }
    }
}