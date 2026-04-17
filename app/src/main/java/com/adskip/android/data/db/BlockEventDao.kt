package com.adskip.android.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BlockEventDao {
    @Insert
    suspend fun insert(event: BlockEvent)

    @Query("SELECT COUNT(*) FROM block_events")
    fun countAll(): Flow<Int>

    @Query("SELECT COUNT(*) FROM block_events WHERE timestamp >= :startOfDay")
    fun countToday(startOfDay: Long): Flow<Int>

    @Query("SELECT * FROM block_events ORDER BY timestamp DESC LIMIT :limit")
    fun getRecent(limit: Int): Flow<List<BlockEvent>>
}
