package com.runscape.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface RunCacheDao {
    @Query("SELECT * FROM runs_cache")
    suspend fun getAllRuns(): List<RunCacheEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRun(run: RunCacheEntity)
}
