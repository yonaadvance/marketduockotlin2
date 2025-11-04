package com.example.marketduoc.viewmodel

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.marketduoc.data.local.dao.ArticuloDao // <-- Importa tu DAO
import com.example.marketduoc.data.model.Articulo // <-- Importa tu Modelo
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel que maneja la lógica de negocio para los Artículos.
 * Recibe el DAO como parámetro (Inyección de Dependencias).
 */
class ArticuloViewModel(private val dao: ArticuloDao) : ViewModel() {

    // 1. READ (Leer): Expone un StateFlow reactivo de la lista de artículos.
    //    La UI (HomeScreen) observará esto.
    //    Usamos .stateIn para convertir el Flow de Room en un StateFlow.
    val todosLosArticulos: StateFlow<List<Articulo>> = dao.obtenerTodosLosArticulos()
        .stateIn(
            scope = viewModelScope, // Se ata al ciclo de vida del ViewModel
            started = SharingStarted.WhileSubscribed(5000L), // Empieza a observar cuando la UI está activa
            initialValue = emptyList() // Valor inicial (lista vacía)
        )

    // 2. CREATE (Crear): Función que la UI llamará para guardar un nuevo artículo.
    //    Usa viewModelScope.launch para ejecutar la inserción (que es 'suspend')
    //    en una corutina.
    fun insertarArticulo(titulo: String, descripcion: String, precio: String, fotoUri: Uri) {
        viewModelScope.launch {
            try {
                val nuevoArticulo = Articulo(
                    titulo = titulo,
                    descripcion = descripcion,
                    // Convertimos el precio de String a Double de forma segura
                    precio = precio.toDoubleOrNull() ?: 0.0,
                    fotoUri = fotoUri.toString() // Guardamos la URI como String
                )
                dao.insertarArticulo(nuevoArticulo)
            } catch (e: Exception) {
                // Manejo de error si, por ejemplo, el precio no es un número válido
                Log.e("ArticuloViewModel", "Error al insertar artículo: ${e.message}")
            }
        }
    }
}