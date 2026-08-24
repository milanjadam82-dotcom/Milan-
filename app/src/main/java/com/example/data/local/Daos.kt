package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entities.AiHistoryEntity
import com.example.data.local.entities.CalendarEntity
import com.example.data.local.entities.DraftVideoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CalendarDao {
    @Query("SELECT * FROM calendar_items ORDER BY scheduledDate ASC, scheduledTime ASC")
    fun getAllEvents(): Flow<List<CalendarEntity>>

    @Query("SELECT * FROM calendar_items WHERE status = :status ORDER BY scheduledDate ASC")
    fun getEventsByStatus(status: String): Flow<List<CalendarEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: CalendarEntity): Long

    @Update
    suspend fun update(event: CalendarEntity)

    @Delete
    suspend fun delete(event: CalendarEntity)

    @Query("DELETE FROM calendar_items WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface DraftVideoDao {
    @Query("SELECT * FROM video_drafts ORDER BY updatedAt DESC")
    fun getAllDrafts(): Flow<List<DraftVideoEntity>>

    @Query("SELECT * FROM video_drafts WHERE id = :id")
    suspend fun getDraftById(id: Long): DraftVideoEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(draft: DraftVideoEntity): Long

    @Update
    suspend fun update(draft: DraftVideoEntity)

    @Delete
    suspend fun delete(draft: DraftVideoEntity)
}

@Dao
interface AiHistoryDao {
    @Query("SELECT * FROM ai_generation_history ORDER BY createdAt DESC LIMIT 50")
    fun getRecentHistory(): Flow<List<AiHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(history: AiHistoryEntity): Long
}
