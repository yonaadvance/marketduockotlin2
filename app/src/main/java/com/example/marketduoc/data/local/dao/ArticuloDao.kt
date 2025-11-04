package com.example.marketduoc.data.local.dao


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.marketduoc.data.model.Articulo // Importamos el modelo creado
import kotlinx.coroutines.flow.Flow // Necesario para la lectura reactiva

// La anotación @Dao marca esta interfaz como el punto de acceso principal a la base de datos
@Dao
interface ArticuloDao {

    // 1. CREATE: Inserta un nuevo artículo. Usamos suspend para Corrutinas
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarArticulo(articulo: Articulo)

    // 2. READ: Obtiene todos los artículos. Devuelve Flow<List<Articulo>> para reactividad en la UI
    @Query("SELECT * FROM articulos ORDER BY id DESC")
    fun obtenerTodosLosArticulos(): Flow<List<Articulo>>

    // NOTA: Para el requisito de persistencia, con CREATE y READ es suficiente.
    // Omitiremos DELETE/UPDATE por ahora para mantenerlo simple.
}