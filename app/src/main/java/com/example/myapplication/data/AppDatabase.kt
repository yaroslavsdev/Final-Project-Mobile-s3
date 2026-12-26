package com.example.myapplication.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.myapplication.ui.components.SetCardData

@Database(entities = [SetCardData::class], version = 1, exportSchema = false)
@TypeConverters(Convert::class)

abstract class AppDatabase : RoomDatabase() {
    abstract fun setDao(): SetDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sets_database"
                ).build().also { instance = it }
            }
        }
    }
}