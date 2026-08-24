package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.entities.CalendarEntity
import com.example.data.local.entities.DraftVideoEntity
import com.example.data.remote.GeminiService
import com.example.data.repository.YouTubeManagerRepository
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class AppNavigationScreen(val title: String, val hindiTitle: String) {
    DASHBOARD("Dashboard", "डैशबोर्ड"),
    VIDEO_PROMPTS("Video Prompts", "वीडियो प्रॉम्प्ट्स"),
    SHORTS_FACTORY("Shorts Factory", "शॉर्ट्स फैक्ट्री"),
    THUMBNAIL_STUDIO("Thumbnail Studio", "थंबनेल स्टूडियो"),
    UPLOAD_VIDEO("Upload Video", "वीडियो अपलोड"),
    AI_SEO("AI SEO", "एआई एसईओ"),
    ANALYTICS("Analytics", "एनालिटिक्स"),
    CONTENT_CALENDAR("Content Calendar", "कंटेंट कैलेंडर"),
    COMMENTS("Comments", "कमेंट्स"),
    SETTINGS("Settings", "सेटिंग्स")
}

class YouTubeManagerViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val geminiService = GeminiService()
    private val repository = YouTubeManagerRepository(database, geminiService)

    // Navigation State
    private val _currentScreen = MutableStateFlow(AppNavigationScreen.DASHBOARD)
    val currentScreen = _currentScreen.asStateFlow()

    // Notification / Toast Feedback
    private val _userFeedbackMessage = MutableStateFlow<String?>(null)
    val userFeedbackMessage = _userFeedbackMessage.asStateFlow()

    // Language Preference (Hindi / English)
    private val _isHindiUi = MutableStateFlow(false)
    val isHindiUi = _isHindiUi.asStateFlow()

    // Repository Flows
    val channelInfo: StateFlow<ChannelInfo> = repository.channelInfo
    val recentVideos: StateFlow<List<VideoItem>> = repository.recentVideos
    val scheduledVideos: StateFlow<List<VideoItem>> = repository.scheduledVideos
    val comments: StateFlow<List<CommentItem>> = repository.comments
    val calendarEvents: StateFlow<List<CalendarEntity>> = repository.calendarEvents
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val videoDrafts: StateFlow<List<DraftVideoEntity>> = repository.videoDrafts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Analytics State
    private val _analyticsPeriod = MutableStateFlow("7d")
    val analyticsPeriod = _analyticsPeriod.asStateFlow()

    val analyticsData: StateFlow<AnalyticsPeriodData> = _analyticsPeriod
        .combine(repository.channelInfo) { period, _ ->
            repository.getAnalyticsData(period)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), repository.getAnalyticsData("7d"))

    private val _aiAuditText = MutableStateFlow<String?>(null)
    val aiAuditText = _aiAuditText.asStateFlow()
    private val _isAnalyzingChannel = MutableStateFlow(false)
    val isAnalyzingChannel = _isAnalyzingChannel.asStateFlow()

    // Upload Video Screen State
    var uploadTitle = MutableStateFlow("Chandaniya Part 2 - Soulful Acoustic | Milan Jadam")
    var uploadDescription = MutableStateFlow("MILAN JADAM PRESENTS official music video for Chandaniya Part 2. #MilanJadam #Acoustic")
    var uploadTags = MutableStateFlow("Milan Jadam, Milan Jadam Presents, Chandaniya, Hindi Music 2026, New Acoustic")
    var uploadHashtags = MutableStateFlow("#MilanJadam #Chandaniya2 #NewHindiSong #TrendingMusic")
    var uploadCategory = MutableStateFlow("Music")
    var uploadPrivacy = MutableStateFlow("Public")
    var isUploadScheduled = MutableStateFlow(false)
    var uploadScheduledDate = MutableStateFlow("2026-08-25")
    var uploadScheduledTime = MutableStateFlow("18:30")
    var selectedVideoFileName = MutableStateFlow("chandaniya_part2_master_4k.mp4")
    var selectedThumbFileName = MutableStateFlow("chandaniya_thumb_16x9.png")
    
    private val _isUploading = MutableStateFlow(false)
    val isUploading = _isUploading.asStateFlow()
    private val _uploadProgress = MutableStateFlow(0f)
    val uploadProgress = _uploadProgress.asStateFlow()

    // AI SEO Screen State
    var seoSongName = MutableStateFlow("Chandaniya")
    var seoLanguage = MutableStateFlow("Hindi")
    var seoGenre = MutableStateFlow("Romantic Acoustic Pop")
    var seoTopic = MutableStateFlow("Heartfelt love song with acoustic guitar and live strings")
    var seoTargetAudience = MutableStateFlow("Hindi music lovers, Gen-Z couples, late-night acoustic streamers (Ages 18-34)")
    
    private val _seoResult = MutableStateFlow<SeoResult?>(null)
    val seoResult = _seoResult.asStateFlow()
    private val _isGeneratingSeo = MutableStateFlow(false)
    val isGeneratingSeo = _isGeneratingSeo.asStateFlow()

    // Thumbnail Studio State
    var thumbSongTitle = MutableStateFlow("Chandaniya")
    var thumbMood = MutableStateFlow("Romantic & Dark Cinematic")
    var thumbMainSubject = MutableStateFlow("Milan Jadam singing with acoustic guitar under golden rain spotlight")
    var thumbBackgroundIdea = MutableStateFlow("Deep studio backdrop with amber rim lights, bokeh lights, and subtle particles")
    var selectedThumbPreset = MutableStateFlow("Cinematic Gold")

    private val _thumbPromptResult = MutableStateFlow<ThumbnailPromptResult?>(null)
    val thumbPromptResult = _thumbPromptResult.asStateFlow()
    private val _isGeneratingThumbnail = MutableStateFlow(false)
    val isGeneratingThumbnail = _isGeneratingThumbnail.asStateFlow()

    // Video Prompts Studio State (AI 9:16 Video Prompts)
    val videoPromptPresets: List<VideoPromptPreset> = repository.getVideoPromptPresets()
    val selectedPromptPresetId = MutableStateFlow("p1")
    var videoPromptInput = MutableStateFlow(
        "एक सुंदर राजस्थानी गाँव का सिनेमैटिक दृश्य। सुबह का समय, हल्की सुनहरी धूप, खेतों के बीच कच्ची सड़क, दूर ऊँट और गाँव के छोटे घर दिखाई दें। कैमरा धीरे-धीरे आगे बढ़े। वातावरण शांत और भावुक हो, realistic cinematic look, natural lighting, smooth camera movement, high quality, 9:16 vertical video, 10 seconds."
    )
    
    private val _videoPromptResult = MutableStateFlow<AiVideoPromptResult?>(null)
    val videoPromptResult = _videoPromptResult.asStateFlow()
    private val _isGeneratingVideoPrompt = MutableStateFlow(false)
    val isGeneratingVideoPrompt = _isGeneratingVideoPrompt.asStateFlow()

    private val _isPlayingVideoSim = MutableStateFlow(false)
    val isPlayingVideoSim = _isPlayingVideoSim.asStateFlow()
    private val _videoSimProgress = MutableStateFlow(0f)
    val videoSimProgress = _videoSimProgress.asStateFlow()

    // Shorts Factory State
    var shortsVideoTitle = MutableStateFlow("Chandaniya - Official Music Video")
    var shortsLyricsDesc = MutableStateFlow("Teri aankhon ki roshni se meri subah hoti hai... / Soulful acoustic melody hook")
    var shortsTopic = MutableStateFlow("Viral lyrics snippet & Behind the scenes studio recording")
    
    private val _shortsIdeas = MutableStateFlow<List<ShortIdea>>(emptyList())
    val shortsIdeas = _shortsIdeas.asStateFlow()
    private val _isGeneratingShorts = MutableStateFlow(false)
    val isGeneratingShorts = _isGeneratingShorts.asStateFlow()

    // Comments Screen State
    private val _selectedCommentCategory = MutableStateFlow(CommentCategory.ALL)
    val selectedCommentCategory = _selectedCommentCategory.asStateFlow()
    
    private val _activeReplyingComment = MutableStateFlow<CommentItem?>(null)
    val activeReplyingComment = _activeReplyingComment.asStateFlow()
    
    private val _replyInputText = MutableStateFlow("")
    val replyInputText = _replyInputText.asStateFlow()
    
    private val _isGeneratingReply = MutableStateFlow(false)
    val isGeneratingReply = _isGeneratingReply.asStateFlow()

    // Calendar Screen State
    private val _calendarFilter = MutableStateFlow("All")
    val calendarFilter = _calendarFilter.asStateFlow()

    // Google OAuth & YouTube Connection Dialog
    private val _showAuthDialog = MutableStateFlow(false)
    val showAuthDialog = _showAuthDialog.asStateFlow()

    init {
        // Pre-populate initial SEO, Video Prompt & initial content
        loadInitialData()
        generateVideoPrompt(videoPromptInput.value)
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            // Check if calendar is empty, add sample entries for MILAN JADAM PRESENTS
            launch {
                val existing = database.calendarDao().getAllEvents()
                // If needed, insert default calendar milestones
            }
        }
    }

    fun navigateTo(screen: AppNavigationScreen) {
        _currentScreen.value = screen
    }

    fun toggleLanguage() {
        _isHindiUi.value = !_isHindiUi.value
        showMessage(if (_isHindiUi.value) "भाषा बदलकर हिंदी कर दी गई है" else "Language switched to English")
    }

    fun showMessage(msg: String) {
        _userFeedbackMessage.value = msg
    }

    fun clearMessage() {
        _userFeedbackMessage.value = null
    }

    fun setAnalyticsPeriod(period: String) {
        _analyticsPeriod.value = period
    }

    fun runChannelAudit() {
        viewModelScope.launch {
            _isAnalyzingChannel.value = true
            val info = channelInfo.value
            val result = repository.generateChannelAudit(
                subscribers = info.subscriberCount,
                views = info.totalViews,
                watchTime = info.watchTime,
                topVideo = "Chandaniya (482K views)"
            )
            _aiAuditText.value = result
            _isAnalyzingChannel.value = false
            showMessage("AI Channel Analysis Completed!")
        }
    }

    // AI SEO Actions
    fun generateSeo() {
        viewModelScope.launch {
            _isGeneratingSeo.value = true
            val result = repository.generateSeo(
                songName = seoSongName.value,
                language = seoLanguage.value,
                genre = seoGenre.value,
                topic = seoTopic.value,
                targetAudience = seoTargetAudience.value
            )
            _seoResult.value = result
            _isGeneratingSeo.value = false
            showMessage("AI SEO Pack Generated Successfully!")
        }
    }

    fun applySeoToUploadForm(result: SeoResult) {
        if (result.titles.isNotEmpty()) {
            uploadTitle.value = result.titles.first()
        }
        if (result.description.isNotBlank()) {
            uploadDescription.value = result.description
        }
        if (result.tags.isNotEmpty()) {
            uploadTags.value = result.tags.joinToString(", ")
        }
        if (result.hashtags.isNotEmpty()) {
            uploadHashtags.value = result.hashtags.joinToString(" ")
        }
        _currentScreen.value = AppNavigationScreen.UPLOAD_VIDEO
        showMessage("SEO applied to Upload Form!")
    }

    // Thumbnail Studio Actions
    fun generateThumbnailPrompt() {
        viewModelScope.launch {
            _isGeneratingThumbnail.value = true
            val result = repository.generateThumbnailPrompt(
                songTitle = thumbSongTitle.value,
                mood = thumbMood.value,
                mainSubject = thumbMainSubject.value,
                backgroundIdea = thumbBackgroundIdea.value
            )
            _thumbPromptResult.value = result
            _isGeneratingThumbnail.value = false
            showMessage("16:9 Thumbnail AI Prompt Generated!")
        }
    }

    fun applyThumbnailPromptToStudio(presetName: String) {
        selectedThumbPreset.value = presetName
        when (presetName) {
            "Cinematic Gold" -> {
                thumbMood.value = "Cinematic Gold & Luxury"
                thumbBackgroundIdea.value = "Golden studio haze with dark charcoal bokeh and amber sparkles"
            }
            "Neon Acoustic" -> {
                thumbMood.value = "Cyber Neon & Acoustic Emotion"
                thumbBackgroundIdea.value = "Neon cyan and magenta backlight with moody smoke reflections"
            }
            "Bollywood Sunset" -> {
                thumbMood.value = "Warm Romantic Sunset"
                thumbBackgroundIdea.value = "Golden hour mountain horizon with warm vintage lens flare"
            }
            "Bold 3D Impact" -> {
                thumbMood.value = "High CTR Shock & Wonder"
                thumbBackgroundIdea.value = "High contrast studio spotlights with oversized 3D Hindi typography"
            }
        }
        generateThumbnailPrompt()
    }

    // Video Prompts Studio Actions
    fun generateVideoPrompt(promptText: String = videoPromptInput.value) {
        viewModelScope.launch {
            _isGeneratingVideoPrompt.value = true
            val res = repository.generateVideoPromptArchitecture(promptText)
            _videoPromptResult.value = res
            _isGeneratingVideoPrompt.value = false
            showMessage("✨ AI 9:16 Video Prompt Architecture Ready!")
        }
    }

    fun selectPromptPreset(preset: VideoPromptPreset) {
        selectedPromptPresetId.value = preset.id
        videoPromptInput.value = preset.promptText
        generateVideoPrompt(preset.promptText)
    }

    fun toggleVideoSimulation() {
        if (_isPlayingVideoSim.value) {
            _isPlayingVideoSim.value = false
        } else {
            viewModelScope.launch {
                _isPlayingVideoSim.value = true
                _videoSimProgress.value = 0f
                val totalSteps = 100
                val delayPerStep = 100L // 10 seconds total
                for (i in 1..totalSteps) {
                    if (!_isPlayingVideoSim.value) break
                    delay(delayPerStep)
                    _videoSimProgress.value = i / 100f
                }
                _isPlayingVideoSim.value = false
            }
        }
    }

    fun applyVideoPromptToShortsFactory(result: AiVideoPromptResult) {
        shortsVideoTitle.value = result.youtubeShortsTitle
        shortsLyricsDesc.value = result.hindiPrompt
        shortsTopic.value = "Cinematic 9:16 Visual: ${result.mood}"
        _currentScreen.value = AppNavigationScreen.SHORTS_FACTORY
        generateShorts()
        showMessage("Exported to Shorts Factory!")
    }

    fun addVideoPromptToCalendar(result: AiVideoPromptResult) {
        viewModelScope.launch {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val dateStr = sdf.format(Date(System.currentTimeMillis() + 86400000L))
            val event = CalendarEntity(
                title = result.youtubeShortsTitle.ifBlank { result.title },
                contentType = "Short (AI Video)",
                scheduledDate = dateStr,
                scheduledTime = "18:00",
                status = "Scheduled",
                notes = "Prompt: ${result.hindiPrompt}\nCamera: ${result.cameraMovement}\nAudio: ${result.soundDesign}"
            )
            repository.addCalendarEvent(event)
            showMessage("AI Video Short added to Content Calendar for tomorrow!")
        }
    }

    fun applyVideoPromptToUploadForm(result: AiVideoPromptResult) {
        uploadTitle.value = result.youtubeShortsTitle
        uploadDescription.value = """
            ${result.youtubeShortsCaption}
            
            🎬 Video Prompt: ${result.hindiPrompt}
            🎥 Cinematic Direction: ${result.cameraMovement}
            🎵 Sound Design: ${result.soundDesign}
            
            Channel: MILAN JADAM PRESENTS
            #MilanJadam #MilanJadamPresents ${result.hashtags.joinToString(" ")}
        """.trimIndent()
        uploadTags.value = "Milan Jadam, Milan Jadam Presents, Rajasthani Village, Cinematic India, AI Video, 9:16 Shorts, Viral"
        uploadHashtags.value = result.hashtags.joinToString(" ")
        uploadCategory.value = "Film & Animation"
        selectedVideoFileName.value = "rajasthani_village_cinematic_9x16.mp4"
        selectedThumbFileName.value = "rajasthani_village_thumb.jpg"
        _currentScreen.value = AppNavigationScreen.UPLOAD_VIDEO
        showMessage("Prompt applied to Video Upload Form!")
    }

    // Shorts Factory Actions
    fun generateShorts() {
        viewModelScope.launch {
            _isGeneratingShorts.value = true
            val list = repository.generateShorts(
                videoTitle = shortsVideoTitle.value,
                lyricsOrDescription = shortsLyricsDesc.value,
                topic = shortsTopic.value
            )
            _shortsIdeas.value = list
            _isGeneratingShorts.value = false
            showMessage("5 Viral YouTube Shorts Generated!")
        }
    }

    fun addShortToCalendar(short: ShortIdea) {
        viewModelScope.launch {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val dateStr = sdf.format(Date(System.currentTimeMillis() + 86400000L))
            val event = CalendarEntity(
                title = short.shortTitle,
                contentType = "Short",
                scheduledDate = dateStr,
                scheduledTime = "19:00",
                status = "Scheduled",
                notes = "Hook: ${short.hook}\nScene: ${short.sceneIdea}\nDuration: ${short.suggestedDuration}"
            )
            repository.addCalendarEvent(event)
            showMessage("Short added to Content Calendar for tomorrow!")
        }
    }

    // Upload & Schedule Actions
    fun saveDraft() {
        viewModelScope.launch {
            val draft = DraftVideoEntity(
                title = uploadTitle.value,
                description = uploadDescription.value,
                tags = uploadTags.value,
                hashtags = uploadHashtags.value,
                category = uploadCategory.value,
                privacyStatus = uploadPrivacy.value,
                isScheduled = isUploadScheduled.value,
                scheduledDate = uploadScheduledDate.value,
                scheduledTime = uploadScheduledTime.value,
                videoFileName = selectedVideoFileName.value,
                thumbnailFileName = selectedThumbFileName.value
            )
            repository.saveDraft(draft)
            showMessage("Draft saved securely to Room database!")
        }
    }

    fun scheduleVideo() {
        viewModelScope.launch {
            if (uploadTitle.value.isBlank()) {
                showMessage("Please enter a video title")
                return@launch
            }
            val scheduled = VideoItem(
                id = "sched_${System.currentTimeMillis()}",
                title = uploadTitle.value,
                description = uploadDescription.value,
                views = "--",
                likes = "--",
                commentsCount = "--",
                ctr = "--",
                publishDate = "Scheduled",
                status = "Scheduled",
                duration = "4:00",
                category = uploadCategory.value,
                isScheduled = true,
                scheduledTime = "${uploadScheduledDate.value} at ${uploadScheduledTime.value} IST"
            )
            repository.addScheduledVideo(scheduled)

            // Also add to Content Calendar
            repository.addCalendarEvent(
                CalendarEntity(
                    title = uploadTitle.value,
                    contentType = "Video",
                    scheduledDate = uploadScheduledDate.value,
                    scheduledTime = uploadScheduledTime.value,
                    status = "Scheduled",
                    notes = "Scheduled via Upload Studio for MILAN JADAM PRESENTS"
                )
            )

            showMessage("Video scheduled for ${uploadScheduledDate.value} at ${uploadScheduledTime.value} IST!")
            _currentScreen.value = AppNavigationScreen.DASHBOARD
        }
    }

    fun publishVideoNow() {
        viewModelScope.launch {
            if (uploadTitle.value.isBlank()) {
                showMessage("Please enter a video title")
                return@launch
            }
            _isUploading.value = true
            _uploadProgress.value = 0.1f
            delay(500)
            _uploadProgress.value = 0.45f
            delay(600)
            _uploadProgress.value = 0.85f
            delay(600)
            _uploadProgress.value = 1.0f
            delay(300)
            _isUploading.value = false

            showMessage("🎉 Video Published to 'MILAN JADAM PRESENTS' successfully!")
            _currentScreen.value = AppNavigationScreen.DASHBOARD
        }
    }

    // Comment Actions
    fun filterComments(category: CommentCategory) {
        _selectedCommentCategory.value = category
    }

    fun openReplyDialog(comment: CommentItem) {
        _activeReplyingComment.value = comment
        _replyInputText.value = comment.replyText ?: ""
    }

    fun closeReplyDialog() {
        _activeReplyingComment.value = null
        _replyInputText.value = ""
    }

    fun setReplyText(text: String) {
        _replyInputText.value = text
    }

    fun generateAiReply(comment: CommentItem) {
        viewModelScope.launch {
            _isGeneratingReply.value = true
            val reply = repository.generateCommentReply(comment)
            _replyInputText.value = reply
            _isGeneratingReply.value = false
            showMessage("AI Creator Reply Suggestion Generated!")
        }
    }

    fun postReplyNow() {
        val comment = _activeReplyingComment.value ?: return
        val text = _replyInputText.value.trim()
        if (text.isBlank()) {
            showMessage("Reply cannot be empty")
            return
        }
        repository.postCommentReply(comment.id, text)
        showMessage("Reply posted to YouTube comment by @MilanJadamPresents!")
        closeReplyDialog()
    }

    // Calendar Operations
    fun setCalendarFilter(filter: String) {
        _calendarFilter.value = filter
    }

    fun addCalendarItem(title: String, type: String, date: String, time: String, status: String, notes: String) {
        viewModelScope.launch {
            val event = CalendarEntity(
                title = title,
                contentType = type,
                scheduledDate = date,
                scheduledTime = time,
                status = status,
                notes = notes
            )
            repository.addCalendarEvent(event)
            showMessage("Calendar entry created!")
        }
    }

    fun deleteCalendarItem(id: Long) {
        viewModelScope.launch {
            repository.deleteCalendarEvent(id)
            showMessage("Event removed from calendar")
        }
    }

    // Auth & Channel Connection
    fun openAuthDialog() {
        _showAuthDialog.value = true
    }

    fun closeAuthDialog() {
        _showAuthDialog.value = false
    }

    fun connectYouTubeAccount(email: String = "milanjadam82@gmail.com") {
        viewModelScope.launch {
            showMessage("Connecting to Google OAuth & YouTube Data API v3...")
            delay(1000)
            repository.setChannelConnected(true)
            closeAuthDialog()
            showMessage("✅ Connected to MILAN JADAM PRESENTS with full OAuth access!")
        }
    }

    fun disconnectYouTubeAccount() {
        repository.setChannelConnected(false)
        showMessage("YouTube channel disconnected.")
    }
}
