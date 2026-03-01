package com.runscape.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tiles_cache")
data class TileCacheEntity(
    @PrimaryKey val h3Index: String,
    val ownerId: String?,
    val crewId: String?,
    val colourHex: String,
    val expiresAt: Long,
    val isGhost: Boolean,
    val decayStage: Int = 0,
    val syncPending: Boolean = false,
    val cachedAt: Long = System.currentTimeMillis()
)
