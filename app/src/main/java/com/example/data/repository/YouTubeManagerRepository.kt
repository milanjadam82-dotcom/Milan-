package com.example.data.repository

import com.example.data.local.AppDatabase
import com.example.data.local.entities.AiHistoryEntity
import com.example.data.local.entities.CalendarEntity
import com.example.data.local.entities.DraftVideoEntity
import com.example.data.remote.GeminiService
import com.example.model.AiVideoPromptResult
import com.example.model.AnalyticsPeriodData
import com.example.model.ChannelInfo
import com.example.model.CommentCategory
import com.example.model.CommentItem
import com.example.model.SeoResult
import com.example.model.ShortIdea
import com.example.model.ThumbnailPromptResult
import com.example.model.VideoItem
import com.example.model.VideoPromptPreset
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class YouTubeManagerRepository(
    private val database: AppDatabase,
    private val geminiService: GeminiService
) {
    private val _channelInfo = MutableStateFlow(
        ChannelInfo(
            channelName = "MILAN JADAM PRESENTS",
            handle = "@MilanJadamPresents",
            subscriberCount = "142.5K",
            rawSubscribers = 142500,
            totalViews = "12.8M",
            rawViews = 12840000,
            videoCount = 186,
            watchTime = "485.2K hrs",
            viewsLast7Days = "245.8K (+18.4%)",
            subscriberGrowth7Days = "+1,820 this week",
            isConnected = true,
            connectedEmail = "milanjadam82@gmail.com",
            connectionStatus = "Active • YouTube Data API v3 & Google OAuth",
            lastSynced = "Synced just now"
        )
    )
    val channelInfo = _channelInfo.asStateFlow()

    private val _recentVideos = MutableStateFlow(
        listOf(
            VideoItem(
                id = "v1",
                title = "Chandaniya - Official Music Video | Milan Jadam Presents",
                description = "Heartfelt romantic melody in Hindi featuring soulful acoustic arrangements.",
                views = "482.4K",
                likes = "34.2K",
                commentsCount = "1,842",
                ctr = "11.2%",
                publishDate = "3 days ago",
                status = "Public",
                duration = "4:12",
                category = "Music",
                tags = listOf("Milan Jadam", "Chandaniya", "Romantic Hindi", "Acoustic"),
                hashtags = listOf("#MilanJadam", "#Chandaniya", "#NewSong2026")
            ),
            VideoItem(
                id = "v2",
                title = "Dil Ki Dhadkan (Lyrical Video) | Milan Jadam",
                description = "Lyrical music video for Dil Ki Dhadkan with high-definition visual typography.",
                views = "890.1K",
                likes = "76.5K",
                commentsCount = "3,210",
                ctr = "9.8%",
                publishDate = "2 weeks ago",
                status = "Public",
                duration = "3:48",
                category = "Music",
                tags = listOf("Dil Ki Dhadkan", "Milan Jadam Presents", "Lyrical Video"),
                hashtags = listOf("#DilKiDhadkan", "#MilanJadamPresents")
            ),
            VideoItem(
                id = "v3",
                title = "O Re Piya (Acoustic Unplugged Session)",
                description = "Live in studio recording with Milan Jadam on acoustic guitar.",
                views = "1.2M",
                likes = "115.0K",
                commentsCount = "5,490",
                ctr = "14.6%",
                publishDate = "1 month ago",
                status = "Public",
                duration = "5:02",
                category = "Music",
                tags = listOf("O Re Piya", "Milan Jadam Unplugged", "Live Acoustic"),
                hashtags = listOf("#ORePiya", "#UnpluggedMusic")
            )
        )
    )
    val recentVideos = _recentVideos.asStateFlow()

    private val _scheduledVideos = MutableStateFlow(
        listOf(
            VideoItem(
                id = "sched1",
                title = "Meethi Baatein - Teaser | Milan Jadam Presents",
                description = "Official teaser for upcoming monsoon track Meethi Baatein.",
                views = "--",
                likes = "--",
                commentsCount = "--",
                ctr = "--",
                publishDate = "Scheduled",
                status = "Scheduled",
                duration = "0:45",
                category = "Music",
                isScheduled = true,
                scheduledTime = "Tomorrow at 6:30 PM IST"
            ),
            VideoItem(
                id = "sched2",
                title = "Studio Vlog: Making of Meethi Baatein EP",
                description = "Behind the scenes in Mumbai studio.",
                views = "--",
                likes = "--",
                commentsCount = "--",
                ctr = "--",
                publishDate = "Scheduled",
                status = "Scheduled",
                duration = "8:20",
                category = "Entertainment",
                isScheduled = true,
                scheduledTime = "Aug 26, 2026 at 7:00 PM IST"
            )
        )
    )
    val scheduledVideos = _scheduledVideos.asStateFlow()

    private val _comments = MutableStateFlow(
        listOf(
            CommentItem(
                id = "c1",
                authorName = "Aarav Sharma",
                authorHandle = "@aarav_beats",
                text = "Bhai Chandaniya song ke vocals next level hain! Kya audio master kiya hai Milan bhai ne! 🔥❤️",
                category = CommentCategory.POSITIVE,
                likes = 142,
                timeAgo = "25m ago",
                videoTitle = "Chandaniya - Official Music Video"
            ),
            CommentItem(
                id = "c2",
                authorName = "Pooja Verma",
                authorHandle = "@pooja_musiclover",
                text = "Next single track kab launch ho raha hai? Waiting eagerly! 🎵",
                category = CommentCategory.QUESTION,
                likes = 89,
                timeAgo = "1h ago",
                videoTitle = "Dil Ki Dhadkan (Lyrical Video)"
            ),
            CommentItem(
                id = "c3",
                authorName = "Rohan Mehta",
                authorHandle = "@rohan_audio",
                text = "Bass mix thoda loud ho sakta tha chorus me, but guitar chords are absolute perfection! 🙏",
                category = CommentCategory.FEEDBACK,
                likes = 34,
                timeAgo = "3h ago",
                videoTitle = "O Re Piya (Acoustic Unplugged Session)"
            ),
            CommentItem(
                id = "c4",
                authorName = "ViralPromo99",
                authorHandle = "@promo_sub_bot",
                text = "Sub4Sub check my channel link in bio for free followers!!!",
                category = CommentCategory.SPAM,
                likes = 0,
                timeAgo = "5h ago",
                videoTitle = "Chandaniya - Official Music Video"
            ),
            CommentItem(
                id = "c5",
                authorName = "Sneha Patel",
                authorHandle = "@sneha_acoustic",
                text = "Is gaane ko sunkar 90s nostalgia aa gaya! Milan Jadam Presents rocks! ❤️🙌",
                category = CommentCategory.POSITIVE,
                likes = 210,
                timeAgo = "8h ago",
                videoTitle = "Chandaniya - Official Music Video"
            )
        )
    )
    val comments = _comments.asStateFlow()

    // Room Flows
    val calendarEvents: Flow<List<CalendarEntity>> = database.calendarDao().getAllEvents()
    val videoDrafts: Flow<List<DraftVideoEntity>> = database.draftVideoDao().getAllDrafts()
    val aiHistory: Flow<List<AiHistoryEntity>> = database.aiHistoryDao().getRecentHistory()

    // Gemini API calls
    suspend fun generateSeo(
        songName: String,
        language: String,
        genre: String,
        topic: String,
        targetAudience: String
    ): SeoResult {
        val result = geminiService.generateSeo(songName, language, genre, topic, targetAudience)
        database.aiHistoryDao().insert(
            AiHistoryEntity(
                type = "SEO",
                inputPrompt = "$songName ($genre - $language)",
                resultJson = result.titles.firstOrNull() ?: ""
            )
        )
        return result
    }

    suspend fun generateThumbnailPrompt(
        songTitle: String,
        mood: String,
        mainSubject: String,
        backgroundIdea: String
    ): ThumbnailPromptResult {
        val result = geminiService.generateThumbnailPrompt(songTitle, mood, mainSubject, backgroundIdea)
        database.aiHistoryDao().insert(
            AiHistoryEntity(
                type = "THUMBNAIL",
                inputPrompt = "$songTitle ($mood)",
                resultJson = result.mainSubject
            )
        )
        return result
    }

    suspend fun generateVideoPromptArchitecture(promptText: String): AiVideoPromptResult {
        val result = geminiService.generateVideoPromptArchitecture(promptText)
        database.aiHistoryDao().insert(
            AiHistoryEntity(
                type = "VIDEO_PROMPT",
                inputPrompt = promptText,
                resultJson = result.title
            )
        )
        return result
    }

    fun getVideoPromptPresets(): List<VideoPromptPreset> {
        return listOf(
            VideoPromptPreset(
                id = "p1",
                titleHindi = "🌄 राजस्थानी गाँव - प्रभात दृश्य",
                titleEnglish = "Rajasthani Village Morning (User Prompt)",
                tag = "9:16 • 10s • Village",
                promptText = "एक सुंदर राजस्थानी गाँव का सिनेमैटिक दृश्य। सुबह का समय, हल्की सुनहरी धूप, खेतों के बीच कच्ची सड़क, दूर ऊँट और गाँव के छोटे घर दिखाई दें। कैमरा धीरे-धीरे आगे बढ़े। वातावरण शांत और भावुक हो, realistic cinematic look, natural lighting, smooth camera movement, high quality, 9:16 vertical video, 10 seconds."
            ),
            VideoPromptPreset(
                id = "p2",
                titleHindi = "🏜️ थार रेगिस्तान सूर्यास्त व ऊँट",
                titleEnglish = "Thar Desert Sunset & Camels",
                tag = "9:16 • 10s • Desert",
                promptText = "थार रेगिस्तान के सुनहरे टीलों पर सूर्यास्त का विहंगम दृश्य। ऊँटों का काफ़िला धीरे-धीरे आगे बढ़ रहा है, सुनहरी रेत पर लम्बी परछाइयाँ, केसरिया और नारंगी आसमान, शांत व भावुक संगीत, 9:16 vertical, smooth cinematic drone motion, 10 seconds."
            ),
            VideoPromptPreset(
                id = "p3",
                titleHindi = "🎻 लोक संगीत साधना - रावणहत्था",
                titleEnglish = "Rajasthani Folk Ravanahatha Musician",
                tag = "9:16 • 10s • Folk Music",
                promptText = "राजस्थानी लोक कलाकार कच्ची ढाणी के बाहर बैठकर रावणहत्था बजा रहे हैं। सुबह की धूप उनके चेहरे और पारंपरिक पगड़ी पर पड़ रही है। भावुक लोक धुन, प्राकृतिक हवा, धीमा कैमरा क्लोज़-अप, realistic 4k, 9:16 vertical, 10 seconds."
            ),
            VideoPromptPreset(
                id = "p4",
                titleHindi = "🏰 शाही हवेली व घूमर लोक नृत्य",
                titleEnglish = "Royal Palace Courtyard Ghoomar",
                tag = "9:16 • 10s • Cultural Dance",
                promptText = "जैसलमेर के पीले पत्थरों से बनी प्राचीन हवेली के चौक में पारंपरिक घूमर नृत्य का सिनेमैटिक दृश्य। कांच के झूमर की रौशनी, सुंदर रंग-बिरंगी पोशाकें, स्लो मोशन कैमरा पैन, 9:16 vertical video, high quality 4k."
            ),
            VideoPromptPreset(
                id = "p5",
                titleHindi = "🌙 तारों भरी रात में रेगिस्तानी ढाणी",
                titleEnglish = "Desert Dhani Starlit Night",
                tag = "9:16 • 10s • Night Aesthetic",
                promptText = "रात के समय रेगिस्तान में जलती हुई अलाव की रोशनी में बैठी राजस्थानी ढाणी, ऊपर नीले आसमान में चमकते अनगिनत तारे (Milky Way), दूर सारंगी की धीमी गूंज, शांत और सम्मोहक वातावरण, 9:16 vertical video."
            )
        )
    }

    suspend fun generateShorts(
        videoTitle: String,
        lyricsOrDescription: String,
        topic: String
    ): List<ShortIdea> {
        val result = geminiService.generateShortsIdeas(videoTitle, lyricsOrDescription, topic)
        database.aiHistoryDao().insert(
            AiHistoryEntity(
                type = "SHORTS",
                inputPrompt = videoTitle,
                resultJson = "${result.size} viral ideas generated"
            )
        )
        return result
    }

    suspend fun generateChannelAudit(
        subscribers: String,
        views: String,
        watchTime: String,
        topVideo: String
    ): String {
        return geminiService.generateChannelAudit(subscribers, views, watchTime, topVideo)
    }

    suspend fun generateCommentReply(comment: CommentItem): String {
        return geminiService.generateCommentReply(comment.text, comment.category, comment.authorName)
    }

    // Comment Actions
    fun updateCommentReplyDraft(commentId: String, draftReply: String) {
        val currentList = _comments.value.toMutableList()
        val index = currentList.indexOfFirst { it.id == commentId }
        if (index != -1) {
            val item = currentList[index]
            currentList[index] = item.copy(replyText = draftReply)
            _comments.value = currentList
        }
    }

    fun postCommentReply(commentId: String, finalReplyText: String) {
        val currentList = _comments.value.toMutableList()
        val index = currentList.indexOfFirst { it.id == commentId }
        if (index != -1) {
            val item = currentList[index]
            currentList[index] = item.copy(
                replyText = finalReplyText,
                isReplyPosted = true
            )
            _comments.value = currentList
        }
    }

    // Calendar Operations
    suspend fun addCalendarEvent(event: CalendarEntity): Long {
        return database.calendarDao().insert(event)
    }

    suspend fun updateCalendarEvent(event: CalendarEntity) {
        database.calendarDao().update(event)
    }

    suspend fun deleteCalendarEvent(id: Long) {
        database.calendarDao().deleteById(id)
    }

    // Draft Video Operations
    suspend fun saveDraft(draft: DraftVideoEntity): Long {
        return database.draftVideoDao().insert(draft)
    }

    suspend fun deleteDraft(draft: DraftVideoEntity) {
        database.draftVideoDao().delete(draft)
    }

    // Scheduling / Upload Simulation
    fun addScheduledVideo(video: VideoItem) {
        val currentList = _scheduledVideos.value.toMutableList()
        currentList.add(0, video)
        _scheduledVideos.value = currentList
    }

    fun setChannelConnected(connected: Boolean) {
        _channelInfo.value = _channelInfo.value.copy(
            isConnected = connected,
            connectionStatus = if (connected) "Active • YouTube Data API v3 & Google OAuth" else "Disconnected"
        )
    }

    fun getAnalyticsData(period: String): AnalyticsPeriodData {
        return when (period) {
            "7d" -> AnalyticsPeriodData(
                periodLabel = "Last 7 Days",
                views = "245.8K",
                viewsChange = "+18.4%",
                subscribers = "+1,820",
                subsChange = "+22.1%",
                watchTime = "9,420 hrs",
                watchTimeChange = "+15.0%",
                likes = "21.4K",
                comments = "1,980",
                avgViewDuration = "2:54 (68%)",
                ctr = "10.4%",
                topVideoTitle = "Chandaniya - Official Music Video",
                topVideoViews = "142.0K views",
                topVideoCtr = "11.2% CTR",
                dailyViews = listOf(28f, 32f, 30f, 38f, 45f, 41f, 52f)
            )
            "28d" -> AnalyticsPeriodData(
                periodLabel = "Last 28 Days",
                views = "1.12M",
                viewsChange = "+24.8%",
                subscribers = "+7,450",
                subsChange = "+19.3%",
                watchTime = "41.8K hrs",
                watchTimeChange = "+21.2%",
                likes = "98.2K",
                comments = "8,410",
                avgViewDuration = "3:10 (72%)",
                ctr = "9.6%",
                topVideoTitle = "Dil Ki Dhadkan (Lyrical Video)",
                topVideoViews = "480.0K views",
                topVideoCtr = "9.8% CTR",
                dailyViews = listOf(20f, 25f, 30f, 28f, 35f, 42f, 48f, 45f, 50f, 55f, 60f, 58f)
            )
            else -> AnalyticsPeriodData(
                periodLabel = "Last 90 Days",
                views = "3.84M",
                viewsChange = "+38.6%",
                subscribers = "+24.9K",
                subsChange = "+31.0%",
                watchTime = "146.5K hrs",
                watchTimeChange = "+34.5%",
                likes = "310.0K",
                comments = "24.5K",
                avgViewDuration = "3:22 (74%)",
                ctr = "9.9%",
                topVideoTitle = "O Re Piya (Acoustic Unplugged)",
                topVideoViews = "1.2M views",
                topVideoCtr = "14.6% CTR",
                dailyViews = listOf(15f, 22f, 30f, 35f, 48f, 52f, 65f, 70f, 85f, 92f, 105f)
            )
        }
    }
}
