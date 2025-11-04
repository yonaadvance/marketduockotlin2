package com.example.marketduoc.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// @Entity define esta Data Class como una tabla llamada "articulos"
@Entity(tableName = "articulos")
data class Articulo(
    // Clave primaria que se autogenera con cada nuevo artículo
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // Datos esenciales para un artículo
    val titulo: String,
    val descripcion: String,
    val precio: Double,

    // Aquí guardaremos la URI de la foto que tomamos con la cámara
    val fotoUri: String
)

