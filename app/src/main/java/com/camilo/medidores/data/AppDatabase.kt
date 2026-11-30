package com.camilo.medidores.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Base de datos de la aplicación. Lista las entidades y la versión del esquema.
@Database(entities = [Medicion::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // Room implementa este método y entrega el DAO
    abstract fun medicionDao(): MedicionDao

    companion object {
        // @Volatile: todos los hilos ven siempre el valor más reciente de la instancia
        @Volatile
        private var instancia: AppDatabase? = null

        // Devuelve siempre la misma base de datos (patrón singleton), creándola si no existe
        fun obtener(context: Context): AppDatabase {
            return instancia ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "medidores.db" // nombre del archivo SQLite en el teléfono
                ).build().also { instancia = it }
            }
        }
    }
}