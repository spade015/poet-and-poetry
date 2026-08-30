package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [PoemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PoemDatabase : RoomDatabase() {
    abstract fun poemDao(): PoemDao

    companion object {
        @Volatile
        private var INSTANCE: PoemDatabase? = null

        fun getInstance(context: Context): PoemDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PoemDatabase::class.java,
                    "poet_database.db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
