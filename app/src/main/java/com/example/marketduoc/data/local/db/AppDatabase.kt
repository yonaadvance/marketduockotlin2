package com.example.marketduoc.data.local.db // <-- En tu paquete 'db'

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.marketduoc.data.local.dao.ArticuloDao // <-- Importa desde 'data.local.dao'
import com.example.marketduoc.data.model.Articulo // <-- Importa desde 'data.model'

@Database(
    entities = [Articulo::class], // Tu tabla de Articulo
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // Función abstracta para tu DAO
    abstract fun articuloDao(): ArticuloDao

    // Patrón Singleton (exacto al del ejemplo SQLite)
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "marketduoc_db" // Nombre del archivo de la base de datos
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}