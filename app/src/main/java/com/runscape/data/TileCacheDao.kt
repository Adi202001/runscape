package com.runscape.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface TileCacheDao {
    @Query("SELECT * FROM tiles_cache")
    suspend fun getAllTiles(): List<TileCacheEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTiles(tiles: List<TileCacheEntity>)

    @Query("SELECT * FROM tiles_cache WHERE syncPending = 1")
    suspend fun getPendingSyncTiles(): List<TileCacheEntity>

    @Query("UPDATE tiles_cache SET syncPending = 0 WHERE h3Index IN (:h3Indexes)")
    suspend fun markSynced(h3Indexes: List<String>)
}
