package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.model.ThumbnailPromptResult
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
import com.example.ui.viewmodel.AppNavigationScreen
import com.example.ui.viewmodel.YouTubeManagerViewModel

@Composable
fun ThumbnailStudioScreen(
    viewModel: YouTubeManagerViewModel,
    modifier: Modifier = Modifier
) {
    val songTitle by viewModel.thumbSongTitle.collectAsStateWithLifecycle()
    val mood by viewModel.thumbMood.collectAsStateWithLifecycle()
    val mainSubject by viewModel.thumbMainSubject.collectAsStateWithLifecycle()
    val bgIdea by viewModel.thumbBackgroundIdea.collectAsStateWithLifecycle()
    val selectedPreset by viewModel.selectedThumbPreset.collectAsStateWithLifecycle()
    val promptResult by viewModel.thumbPromptResult.collectAsStateWithLifecycle()
    val isGenerating by viewModel.isGeneratingThumbnail.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiUi.collectAsStateWithLifecycle()
    val clipboard = LocalClipboardManager.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(StudioDarkBg)
            .padding(horizontal = 16.dp)
            .testTag("thumbnail_studio_screen"),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            StudioSectionHeader(
                title = if (isHindi) "16:9 थंबनेल स्टूडियो" else "16:9 YouTube Thumbnail Studio",
                subtitle = if (isHindi) "हाई सीटीआर थंबनेल प्रॉम्प्ट व कंपोजिशन प्लानर" else "High-CTR 3D Typography & Visual Composition Architect"
            )
        }

        // Live 16:9 Thumbnail Mockup Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "16:9 Visual Preview Mockup",
                        color = GoldAccent,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // 16:9 Aspect Ratio Frame
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.Black)
                            .border(1.dp, StudioBorder, RoundedCornerShape(10.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.milan_channel_banner),
                            contentDescription = "Thumbnail Background",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        // Dark vignette gradient overlay
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Color(0xEE05050A), Color(0x6605050A), Color(0x992B0808))
                                    )
                                )
                        )

                        // 3D Extruded Title Placement (Top Left Quadrant)
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(16.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = YtRed,
                                modifier = Modifier.padding(bottom = 4.dp)
                            ) {
                                Text(
                                    text = "OFFICIAL MUSIC VIDEO",
                                    color = Color.White,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Black,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = songTitle.uppercase(),
                                color = GoldGlow,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Black,
                                maxLines = 1,
                                lineHeight = 22.sp
                            )
                            Text(
                                text = "MILAN JADAM PRESENTS",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // Play badge indicator
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color.Black.copy(alpha = 0.85f))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "4K ULTRA HD",
                                color = GoldAccent,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // Style Preset Chips
        item {
            Text(text = "Style Preset", color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Cinematic Gold", "Neon Acoustic", "Bollywood Sunset", "Bold 3D Impact").forEach { preset ->
                    val isSelected = selectedPreset == preset
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) GoldAccent else StudioCardBg,
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) GoldAccent else StudioBorder),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { viewModel.applyThumbnailPromptToStudio(preset) }
                    ) {
                        Text(
                            text = preset,
                            color = if (isSelected) StudioDarkBg else TextPrimary,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 2.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }

        // Input Fields Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isHindi) "थंबनेल विजुअल डिटेल्स" else "Thumbnail Visual Elements",
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Song Title
                    OutlinedTextField(
                        value = songTitle,
                        onValueChange = { viewModel.thumbSongTitle.value = it },
                        label = { Text("Song / Video Title") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldAccent,
                            unfocusedBorderColor = StudioBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Mood
                    OutlinedTextField(
                        value = mood,
                        onValueChange = { viewModel.thumbMood.value = it },
                        label = { Text("Mood (e.g. Romantic, Cinematic, Dark Luxury)") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldAccent,
                            unfocusedBorderColor = StudioBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Main Subject
                    OutlinedTextField(
                        value = mainSubject,
                        onValueChange = { viewModel.thumbMainSubject.value = it },
                        label = { Text("Main Subject (e.g. Milan Jadam with acoustic mic)") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldAccent,
                            unfocusedBorderColor = StudioBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Background Idea
                    OutlinedTextField(
                        value = bgIdea,
                        onValueChange = { viewModel.thumbBackgroundIdea.value = it },
                        label = { Text("Background Idea (e.g. Studio spotlights, bokeh rain)") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldAccent,
                            unfocusedBorderColor = StudioBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }
        }

        // Action Button
        item {
            AiActionButton(
                text = if (isHindi) "16:9 थंबनेल एआई प्रॉम्प्ट तैयार करें" else "Generate 16:9 AI Thumbnail Prompt",
                onClick = { viewModel.generateThumbnailPrompt() },
                isLoading = isGenerating,
                icon = Icons.Default.Palette,
                modifier = Modifier.testTag("generate_thumbnail_prompt_btn")
            )
        }

        // Output Result Details
        if (promptResult != null) {
            val res = promptResult!!

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "16:9 Composition Architecture",
                        color = GoldAccent,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedButton(
                        onClick = {
                            clipboard.setText(AnnotatedString(res.completePrompt))
                            viewModel.showMessage("Full Midjourney/AI Image Prompt copied!")
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AiCyan),
                        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorderLight),
                        modifier = Modifier.height(34.dp)
                    ) {
                        Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, tint = AiCyan, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Copy Full Prompt", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ThumbnailDetailRow(label = "👤 Main Subject", value = res.mainSubject)
                        ThumbnailDetailRow(label = "🌆 Background", value = res.background)
                        ThumbnailDetailRow(label = "💡 Lighting & Haze", value = res.lighting)
                        ThumbnailDetailRow(label = "📐 Composition & Rule of Thirds", value = res.composition)
                        ThumbnailDetailRow(label = "🔤 3D Typography Placement", value = res.textPlacement)
                        ThumbnailDetailRow(label = "📏 16:9 Specs", value = res.instructions16x9)
                    }
                }
            }

            item {
                CopyBox(
                    label = "🎨 Complete AI Image Generator Prompt",
                    content = res.completePrompt,
                    onCopied = { viewModel.showMessage(it) }
                )
            }
        }
    }
}

@Composable
fun ThumbnailDetailRow(label: String, value: String) {
    Column {
        Text(text = label, color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = value, color = TextPrimary, fontSize = 12.sp, lineHeight = 16.sp)
    }
}
