package com.example.model

data class ChannelInfo(
    val channelName: String = "MILAN JADAM PRESENTS",
    val handle: String = "@MilanJadamPresents",
    val subscriberCount: String = "142.5K",
    val rawSubscribers: Long = 142500,
    val totalViews: String = "12.8M",
    val rawViews: Long = 12840000,
    val videoCount: Int = 186,
    val watchTime: String = "485.2K hrs",
    val viewsLast7Days: String = "245.8K",
    val subscriberGrowth7Days: String = "+1,820",
    val isConnected: Boolean = true,
    val connectedEmail: String = "milanjadam82@gmail.com",
    val connectionStatus: String = "Active • OAuth 2.0 Verified",
    val lastSynced: String = "Just now"
)

data class VideoItem(
    val id: String,
    val title: String,
    val description: String = "",
    val views: String = "0",
    val likes: String = "0",
    val commentsCount: String = "0",
    val ctr: String = "8.4%",
    val publishDate: String = "Today",
    val status: String = "Public", // Public, Scheduled, Draft, Unlisted, Private
    val duration: String = "3:45",
    val category: String = "Music",
    val tags: List<String> = emptyList(),
    val hashtags: List<String> = emptyList(),
    val isScheduled: Boolean = false,
    val scheduledTime: String = ""
)

data class SeoResult(
    val titles: List<String> = emptyList(),
    val description: String = "",
    val tags: List<String> = emptyList(),
    val hashtags: List<String> = emptyList(),
    val keywords: List<String> = emptyList(),
    val pinnedComment: String = ""
)

data class ThumbnailPromptResult(
    val mainSubject: String = "",
    val background: String = "",
    val lighting: String = "",
    val composition: String = "",
    val textPlacement: String = "",
    val instructions16x9: String = "",
    val completePrompt: String = ""
)

data class ShotSegment(
    val timestamp: String,
    val visualAction: String,
    val cameraMovement: String,
    val soundAudio: String
)

data class AiVideoPromptResult(
    val title: String,
    val hindiPrompt: String,
    val englishPrompt: String,
    val duration: String = "10 seconds",
    val aspectRatio: String = "9:16 (Vertical Video)",
    val cameraMovement: String = "Smooth slow forward push / dolly-in (0.8m/s)",
    val lighting: String = "Early morning soft golden sunlight (5600K -> 3200K), natural atmospheric haze",
    val environment: String = "Rajasthani village, green & mustard crop fields, rustic dirt road, distant camel silhouettes, traditional mud huts",
    val mood: String = "Serene, peaceful, emotional (शांत और भावुक)",
    val soundDesign: String = "Melodic Rajasthani Ravanahatha & Sarangi strings, soft desert morning breeze, gentle bird chirping, distant temple bell",
    val shotTimeline: List<ShotSegment> = emptyList(),
    val runwayPrompt: String = "",
    val lumaPrompt: String = "",
    val soraPrompt: String = "",
    val midjourneyFramePrompt: String = "",
    val youtubeShortsTitle: String = "",
    val youtubeShortsCaption: String = "",
    val hashtags: List<String> = emptyList()
)

data class VideoPromptPreset(
    val id: String,
    val titleHindi: String,
    val titleEnglish: String,
    val tag: String,
    val promptText: String
)

data class ShortIdea(
    val id: String,
    val shortTitle: String,
    val hook: String,
    val caption: String,
    val hashtags: List<String>,
    val suggestedDuration: String,
    val sceneIdea: String
)

data class CommentItem(
    val id: String,
    val authorName: String,
    val authorHandle: String,
    val text: String,
    val category: CommentCategory,
    val likes: Int = 0,
    val timeAgo: String = "2h ago",
    val videoTitle: String = "Latest Music Video",
    val replyText: String? = null,
    val isReplyPosted: Boolean = false
)

enum class CommentCategory(val displayName: String) {
    ALL("All"),
    POSITIVE("Positive"),
    QUESTION("Question"),
    FEEDBACK("Feedback"),
    SPAM("Spam-like")
}

data class AnalyticsPeriodData(
    val periodLabel: String,
    val views: String,
    val viewsChange: String,
    val subscribers: String,
    val subsChange: String,
    val watchTime: String,
    val watchTimeChange: String,
    val likes: String,
    val comments: String,
    val avgViewDuration: String,
    val ctr: String,
    val topVideoTitle: String,
    val topVideoViews: String,
    val topVideoCtr: String,
    val dailyViews: List<Float>
)
