package com.runscape.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [TileCacheEntity::class, RunCacheEntity::class], version = 1, exportSchema = false)
abstract class RunScapeDatabase : RoomDatabase() {

    abstract fun tileCacheDao(): TileCacheDao
    abstract fun runCacheDao(): RunCacheDao

    companion object {
        @Volatile
        private var INSTANCE: RunScapeDatabase? = null

        fun getDatabase(context: Context): RunScapeDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RunScapeDatabase::class.java,
                    "runscape_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
