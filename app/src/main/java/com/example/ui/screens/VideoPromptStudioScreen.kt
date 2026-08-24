package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.model.AiVideoPromptResult
import com.example.model.ShotSegment
import com.example.ui.components.AiActionButton
import com.example.ui.components.CopyBox
import com.example.ui.components.StudioSectionHeader
import com.example.ui.theme.AiCyan
import com.example.ui.theme.AiPurple
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioBorderLight
import com.example.ui.theme.StudioCardBg
import com.example.ui.theme.StudioCardElevated
import com.example.ui.theme.StudioDarkBg
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.YtRed
import com.example.ui.viewmodel.YouTubeManagerViewModel

@Composable
fun VideoPromptStudioScreen(
    viewModel: YouTubeManagerViewModel,
    modifier: Modifier = Modifier
) {
    val promptInput by viewModel.videoPromptInput.collectAsStateWithLifecycle()
    val promptResult by viewModel.videoPromptResult.collectAsStateWithLifecycle()
    val isGenerating by viewModel.isGeneratingVideoPrompt.collectAsStateWithLifecycle()
    val selectedPresetId by viewModel.selectedPromptPresetId.collectAsStateWithLifecycle()
    val isPlayingSim by viewModel.isPlayingVideoSim.collectAsStateWithLifecycle()
    val simProgress by viewModel.videoSimProgress.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiUi.collectAsStateWithLifecycle()
    val clipboard = LocalClipboardManager.current

    var selectedExportTab by remember { mutableIntStateOf(0) }
    val exportEngines = listOf("Runway Gen-3", "Luma Dream", "OpenAI Sora", "Midjourney Frame")

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(StudioDarkBg)
            .padding(horizontal = 16.dp)
            .testTag("video_prompt_studio_screen"),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Section Header
        item {
            StudioSectionHeader(
                title = if (isHindi) "एआई वीडियो प्रॉम्प्ट स्टूडियो" else "AI Video Prompt Studio",
                subtitle = if (isHindi) "9:16 सिनेमैटिक विजुअल, कैमरा मूवमेंट व शॉट आर्किटेक्चर" else "9:16 Cinematic Shots, Camera Direction & Multi-Model Exporter"
            )
        }

        // Live 9:16 Vertical Video Preview Simulation Card
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(if (isPlayingSim) SuccessGreen else YtRed)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isHindi) "9:16 सिनेमैटिक दृश्य पूर्वावलोकन" else "9:16 Cinematic Live Preview",
                                color = GoldAccent,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = StudioCardElevated
                        ) {
                            Text(
                                text = "⏱️ 10s • 9:16 Vertical • 4K",
                                color = TextPrimary,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Centered 9:16 Aspect Ratio Frame Container
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(340.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.Black)
                            .border(1.dp, StudioBorderLight, RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        // High-Quality Generated Image
                        Image(
                            painter = painterResource(id = R.drawable.img_rajasthani_village),
                            contentDescription = "Rajasthani Village Morning Cinematic Scene",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        // Vignette & Cinematic Golden Gradient
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color(0x7705050A),
                                            Color.Transparent,
                                            Color(0xCC05050A)
                                        )
                                    )
                                )
                        )

                        // Top Badges inside Frame
                        Row(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = YtRed.copy(alpha = 0.9f)
                            ) {
                                Text(
                                    text = "SHORTS / REELS",
                                    color = Color.White,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Black,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = Color.Black.copy(alpha = 0.75f)
                            ) {
                                Text(
                                    text = "24 FPS CINEMATIC",
                                    color = GoldAccent,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        // Bottom Overlay: Play/Pause, Progress Bar, Camera Direction
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .padding(12.dp)
                        ) {
                            // Camera Motion Indicator
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color.Black.copy(alpha = 0.8f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f)),
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Videocam,
                                        contentDescription = null,
                                        tint = GoldAccent,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Camera: Smooth Forward Dolly 0.8m/s (धूप व कच्ची सड़क की ओर)",
                                        color = Color.White,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }

                            // 10s Timeline Progress Bar
                            LinearProgressIndicator(
                                progress = { simProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(2.dp)),
                                color = GoldAccent,
                                trackColor = Color.White.copy(alpha = 0.3f)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Controls Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = { viewModel.toggleVideoSimulation() },
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(GoldAccent)
                                    ) {
                                        Icon(
                                            imageVector = if (isPlayingSim) Icons.Default.Pause else Icons.Default.PlayArrow,
                                            contentDescription = "Play Simulation",
                                            tint = StudioDarkBg,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    val currentSec = (simProgress * 10f).toInt()
                                    Text(
                                        text = "00:0${currentSec}s / 00:10s",
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Text(
                                    text = "MILAN JADAM PRESENTS",
                                    color = GoldGlow,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Atmosphere Chips
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf("🌅 सुनहरी प्रभात धूप", "🐫 दूर ऊँट काफ़िला", "🌾 हरे व सुनहरे खेत", "🛖 पारम्परिक ढाणी/घर", "🕊️ शांत व भावुक वातावरण").forEach { tag ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = StudioCardElevated,
                                border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder)
                            ) {
                                Text(
                                    text = tag,
                                    color = TextSecondary,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick Preset Selector Pills
        item {
            Column {
                Text(
                    text = if (isHindi) "क्विक सिनेमैटिक वीडियो प्रॉम्प्ट्स" else "Select Cinematic Prompt Preset",
                    color = TextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    viewModel.videoPromptPresets.forEach { preset ->
                        val isSelected = selectedPresetId == preset.id
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) GoldAccent else StudioCardBg,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) GoldAccent else StudioBorder
                            ),
                            modifier = Modifier
                                .clickable { viewModel.selectPromptPreset(preset) }
                                .testTag("preset_${preset.id}")
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = if (isHindi) preset.titleHindi else preset.titleEnglish,
                                    color = if (isSelected) StudioDarkBg else TextPrimary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = preset.tag,
                                    color = if (isSelected) StudioDarkBg.copy(alpha = 0.8f) else TextMuted,
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // Input / Editable Video Prompt Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isHindi) "वीडियो प्रॉम्प्ट विवरण (हिन्दी / English)" else "Video Prompt Text",
                            color = TextPrimary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        IconButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(promptInput))
                                viewModel.showMessage("Prompt text copied!")
                            },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "Copy Prompt",
                                tint = AiCyan,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = promptInput,
                        onValueChange = { viewModel.videoPromptInput.value = it },
                        label = { Text("Video Prompt (10s 9:16 Vertical)") },
                        minLines = 4,
                        maxLines = 8,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_video_prompt"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldAccent,
                            unfocusedBorderColor = StudioBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }
        }

        // Generate Action Button
        item {
            AiActionButton(
                text = if (isHindi) "✨ एआई वीडियो प्रॉम्प्ट व शॉट ब्रेकडाउन तैयार करें" else "✨ Generate AI Video Shot Architecture",
                onClick = { viewModel.generateVideoPrompt() },
                isLoading = isGenerating,
                icon = Icons.Default.AutoAwesome,
                modifier = Modifier.testTag("generate_video_prompt_btn")
            )
        }

        // Output Result Section
        if (promptResult != null) {
            val res = promptResult!!

            // Action Bar: Export to Calendar, Upload, Shorts
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { viewModel.addVideoPromptToCalendar(res) },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = StudioDarkBg),
                        modifier = Modifier.weight(1f).height(40.dp)
                    ) {
                        Icon(imageVector = Icons.Default.CalendarMonth, contentDescription = null, tint = StudioDarkBg, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isHindi) "कैलेंडर में जोड़ें" else "Add to Calendar", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = { viewModel.applyVideoPromptToUploadForm(res) },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = YtRed, contentColor = Color.White),
                        modifier = Modifier.weight(1f).height(40.dp)
                    ) {
                        Icon(imageVector = Icons.Default.CloudUpload, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isHindi) "अपलोड ड्राफ्ट बनाएं" else "Create Upload Draft", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = { viewModel.applyVideoPromptToShortsFactory(res) },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AiCyan),
                        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorderLight),
                        modifier = Modifier.weight(1f).height(40.dp)
                    ) {
                        Icon(imageVector = Icons.Default.ElectricBolt, contentDescription = null, tint = AiCyan, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isHindi) "शॉर्ट्स फैक्ट्री" else "Shorts Factory", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // AI Multi-Model Exporter Tabs
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "🚀 AI Model Prompt Ready-to-Copy",
                            color = GoldAccent,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        TabRow(
                            selectedTabIndex = selectedExportTab,
                            containerColor = StudioCardElevated,
                            contentColor = TextPrimary,
                            indicator = { tabPositions ->
                                TabRowDefaults.SecondaryIndicator(
                                    Modifier.tabIndicatorOffset(tabPositions[selectedExportTab]),
                                    color = GoldAccent
                                )
                            }
                        ) {
                            exportEngines.forEachIndexed { index, title ->
                                Tab(
                                    selected = selectedExportTab == index,
                                    onClick = { selectedExportTab = index },
                                    text = {
                                        Text(
                                            text = title,
                                            fontSize = 11.sp,
                                            fontWeight = if (selectedExportTab == index) FontWeight.Bold else FontWeight.Normal,
                                            color = if (selectedExportTab == index) GoldAccent else TextSecondary
                                        )
                                    }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        val activePrompt = when (selectedExportTab) {
                            0 -> res.runwayPrompt
                            1 -> res.lumaPrompt
                            2 -> res.soraPrompt
                            else -> res.midjourneyFramePrompt
                        }

                        CopyBox(
                            label = "${exportEngines[selectedExportTab]} Prompt (${res.aspectRatio})",
                            content = activePrompt,
                            onCopied = { viewModel.showMessage(it) }
                        )
                    }
                }
            }

            // Shot-by-Shot Timeline Breakdown
            item {
                Text(
                    text = if (isHindi) "🎬 10-सेकंड शॉट-बाय-शॉट टाइमलाइन" else "🎬 10-Second Shot-by-Shot Breakdown",
                    color = GoldAccent,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            itemsIndexed(res.shotTimeline) { index, shot ->
                ShotTimelineCard(index = index + 1, shot = shot)
            }

            // Cinematography & Sound Design Card
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = if (isHindi) "🎥 सिनेमैटोग्राफी व ध्वनि डिज़ाइन विनिर्देश" else "🎥 Cinematography & Sound Design Architecture",
                            color = GoldAccent,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )

                        PromptDetailItem(label = "📐 Aspect Ratio & Duration", value = "${res.aspectRatio} • ${res.duration}")
                        PromptDetailItem(label = "🎥 Camera Motion", value = res.cameraMovement)
                        PromptDetailItem(label = "💡 Lighting & Haze", value = res.lighting)
                        PromptDetailItem(label = "🏜️ Environment & World", value = res.environment)
                        PromptDetailItem(label = "✨ Mood & Atmosphere", value = res.mood)
                        PromptDetailItem(label = "🎵 Sound Design & BGM", value = res.soundDesign)
                    }
                }
            }

            // YouTube Shorts Title & Hashtags Package
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "📱 YouTube Shorts Release Metadata",
                            color = YtRed,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )

                        CopyBox(
                            label = "Viral Title",
                            content = res.youtubeShortsTitle,
                            onCopied = { viewModel.showMessage(it) }
                        )

                        CopyBox(
                            label = "Caption & Pinned Comment",
                            content = res.youtubeShortsCaption,
                            onCopied = { viewModel.showMessage(it) }
                        )

                        CopyBox(
                            label = "Hashtags",
                            content = res.hashtags.joinToString(" "),
                            onCopied = { viewModel.showMessage(it) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShotTimelineCard(index: Int, shot: ShotSegment) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = StudioCardBg),
        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(GoldAccent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "$index", color = StudioDarkBg, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Shot #$index",
                        color = TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = StudioCardElevated
                ) {
                    Text(
                        text = shot.timestamp,
                        color = GoldAccent,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Visual Action
            Text(text = "👁️ Visual Action:", color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = shot.visualAction, color = TextPrimary, fontSize = 12.sp, lineHeight = 16.sp)

            Spacer(modifier = Modifier.height(8.dp))

            // Camera Movement
            Text(text = "🎥 Camera Motion:", color = AiCyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = shot.cameraMovement, color = TextSecondary, fontSize = 11.sp)

            Spacer(modifier = Modifier.height(8.dp))

            // Sound / Audio Cue
            Text(text = "🎵 Sound & Score:", color = AiPurple, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = shot.soundAudio, color = TextSecondary, fontSize = 11.sp)
        }
    }
}

@Composable
fun PromptDetailItem(label: String, value: String) {
    Column {
        Text(text = label, color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = value, color = TextPrimary, fontSize = 12.sp, lineHeight = 16.sp)
    }
}
