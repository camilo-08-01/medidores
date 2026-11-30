package com.camilo.medidores.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Entidad de Room: cada objeto Medicion es una fila de la tabla "mediciones".
@Entity(tableName = "mediciones")
data class Medicion(
    // Clave primaria que se genera sola (1, 2, 3...). El 0 le indica a Room que debe crearla.
    @PrimaryKey(autoGenerate = true) val id: Int = 0,

    // Tipo de medidor guardado como texto: "AGUA", "LUZ" o "GAS"
    val tipo: String,

    // Valor que indica el medidor (admite decimales)
    val valor: Double,

    // Fecha de la lectura en formato AAAA-MM-DD, por ejemplo "2024-01-13"
    val fecha: String
) {
    // Convierte el texto guardado en la base de datos al enum correspondiente
    fun tipoMedidor(): TipoMedidor = TipoMedidor.valueOf(tipo)
}