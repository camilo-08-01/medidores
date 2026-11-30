package com.camilo.medidores.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// DAO: interfaz con las operaciones sobre la tabla. Room genera su implementación.
@Dao
interface MedicionDao {

    // Inserta una medición. "suspend" obliga a llamarla desde una corrutina,
    // así la base de datos nunca bloquea el hilo principal.
    @Insert
    suspend fun insertar(medicion: Medicion)

    // Devuelve todas las mediciones, de la más reciente a la más antigua.
    // Al ser un Flow, la lista se vuelve a emitir sola cada vez que la tabla cambia.
    @Query("SELECT * FROM mediciones ORDER BY fecha DESC, id DESC")
    fun obtenerTodas(): Flow<List<Medicion>>
}