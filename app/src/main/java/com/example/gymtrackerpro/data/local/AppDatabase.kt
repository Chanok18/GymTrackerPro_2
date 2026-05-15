package com.example.gymtrackerpro.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gymtrackerpro.data.model.Rutina
import com.example.gymtrackerpro.data.model.Usuario

// Aumentamos a versión 3 para forzar la limpieza de datos antiguos
@Database(entities = [Usuario::class, Rutina::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao
    abstract fun rutinaDao(): RutinaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gym_tracker_db"
                )
                .fallbackToDestructiveMigration() // Esto borra la base vieja y crea la nueva automáticamente
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
