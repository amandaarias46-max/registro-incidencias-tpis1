
package com.example.registroincidencias

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Incidencia::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun incidenciaDao(): IncidenciaDao
}
