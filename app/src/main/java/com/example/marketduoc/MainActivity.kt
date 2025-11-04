package com.example.marketduoc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.marketduoc.data.local.db.AppDatabase // <-- Importa tu AppDatabase
import com.example.marketduoc.navigation.AppNavigation
import com.example.marketduoc.ui.theme.MarketDuocTheme
import com.example.marketduoc.viewmodel.ArticuloViewModel
import com.example.marketduoc.viewmodel.ArticuloViewModelFactory

class MainActivity : ComponentActivity() {

    // --- Inicialización de la Base de Datos (basado 100% en SQLite/MainActivity.kt) ---
    private val database by lazy { AppDatabase.getDatabase(this) }
    private val dao by lazy { database.articuloDao() }
    private val articuloViewModelFactory by lazy { ArticuloViewModelFactory(dao) }
    // --- Fin Inicialización ---

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MarketDuocTheme {

                // --- CORRECCIÓN DE ERROR 'innerPadding is not used' ---
                // El Scaffold nos da 'innerPadding'. Lo pasamos a AppNavigation.
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding -> // <-- 'innerPadding' se define aquí

                    val articuloViewModel: ArticuloViewModel = viewModel(
                        factory = articuloViewModelFactory
                    )

                    // --- CORRECCIÓN DE ERROR 'No value passed' ---
                    // Ahora le pasamos el 'innerPadding' a AppNavigation
                    AppNavigation(
                        articuloViewModel = articuloViewModel,
                        innerPadding = innerPadding // <-- Y se usa aquí
                    )
                }
                // --- FIN CORRECCIONES ---
            }
        }
    }
}