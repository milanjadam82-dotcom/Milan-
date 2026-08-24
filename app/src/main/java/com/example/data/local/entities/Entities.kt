package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calendar_items")
data class CalendarEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val contentType: String, // Video, Short, Live, Community Post
    val scheduledDate: String, // YYYY-MM-DD
    val scheduledTime: String, // HH:MM
    val status: String, // Idea, Draft, Scheduled, Published
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "video_drafts")
data class DraftVideoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val tags: String, // comma separated
    val hashtags: String, // space separated
    val category: String,
    val privacyStatus: String, // Public, Unlisted, Private
    val isScheduled: Boolean = false,
    val scheduledDate: String = "",
    val scheduledTime: String = "",
    val videoFileName: String = "",
    val thumbnailFileName: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "ai_generation_history")
data class AiHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: String, // SEO, THUMBNAIL, SHORTS, COMMENT_REPLY, CHANNEL_AUDIT
    val inputPrompt: String,
    val resultJson: String,
    val createdAt: Long = System.currentTimeMillis()
)
