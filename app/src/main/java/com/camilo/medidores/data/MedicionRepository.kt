package com.camilo.medidores.data

import kotlinx.coroutines.flow.Flow

// Repositorio: único punto de acceso a los datos. El ViewModel no conoce Room directamente.
class MedicionRepository(private val medicionDao: MedicionDao) {

    // Lista de mediciones que se actualiza sola cuando cambia la base de datos
    val mediciones: Flow<List<Medicion>> = medicionDao.obtenerTodas()

    // Guarda una medición nueva (debe llamarse desde una corrutina)
    suspend fun guardar(medicion: Medicion) {
        medicionDao.insertar(medicion)
    }
}