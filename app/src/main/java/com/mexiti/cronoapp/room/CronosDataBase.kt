package com.mexiti.cronoapp.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mexiti.cronoapp.model.Cronos

//aquí es donde se crea la base de datos. Si hubuieramos agregado otra tabla en "Cronos.kt" llamada oficina por ejemplo, tendríamos que cambiar el parámetro version=1
@Database(entities = [Cronos::class], version = 1, exportSchema = false)
abstract class CronosDataBase:RoomDatabase() {
    abstract fun cronosDao():CronosDatabaseDao
}