package com.example.suplementosdeportivosjt.utils

import android.content.Context
import androidx.room.Room
import com.example.suplementosdeportivosjt.data.AppDatabase

object DatabaseProvider {
    private var instance: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        if (instance == null) {
            instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "suplementos_db"
            )
                .fallbackToDestructiveMigration()
                .build()
        }
        return instance!!
    }
}
