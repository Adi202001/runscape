package com.runscape.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "runs_cache")
data class RunCacheEntity(
    @PrimaryKey val runId: String,
    val startTime: Long,
    val endTime: Long?,
    val distanceMetres: Float,
    val tilesClaimedCount: Int,
    val tilesLostCount: Int,
    val xpEarned: Int,
    val city: String
)
