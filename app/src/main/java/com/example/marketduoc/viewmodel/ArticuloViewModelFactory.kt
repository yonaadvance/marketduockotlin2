package com.example.marketduoc.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.marketduoc.data.local.dao.ArticuloDao // <-- Importa tu DAO

/**
 * Esta clase es la "Fábrica" que construye nuestro ArticuloViewModel.
 * Sigue el patrón exacto de UserViewModelFactory.
 * Su único propósito es recibir el DAO y pasárselo al constructor del ArticuloViewModel.
 */
class ArticuloViewModelFactory(private val dao: ArticuloDao) : ViewModelProvider.Factory {

    // Esta función 'create' es la que el sistema llama
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        // Comprueba si la clase que el sistema está pidiendo es ArticuloViewModel
        if (modelClass.isAssignableFrom(ArticuloViewModel::class.java)) {

            // Si es, la crea pasándole el DAO y la devuelve
            @Suppress("UNCHECKED_CAST")
            return ArticuloViewModel(dao) as T
        }

        // Si pide cualquier otro ViewModel que no conocemos, lanza un error
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}