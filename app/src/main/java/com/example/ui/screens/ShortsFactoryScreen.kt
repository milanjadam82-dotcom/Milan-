package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Videocam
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.ShortIdea
import com.example.ui.components.AiActionButton
import com.example.ui.components.StudioSectionHeader
import com.example.ui.theme.AiCyan
import com.example.ui.theme.GoldAccent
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
fun ShortsFactoryScreen(
    viewModel: YouTubeManagerViewModel,
    modifier: Modifier = Modifier
) {
    val videoTitle by viewModel.shortsVideoTitle.collectAsStateWithLifecycle()
    val lyricsDesc by viewModel.shortsLyricsDesc.collectAsStateWithLifecycle()
    val topic by viewModel.shortsTopic.collectAsStateWithLifecycle()
    val shortsIdeas by viewModel.shortsIdeas.collectAsStateWithLifecycle()
    val isGenerating by viewModel.isGeneratingShorts.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiUi.collectAsStateWithLifecycle()
    val clipboard = LocalClipboardManager.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(StudioDarkBg)
            .padding(horizontal = 16.dp)
            .testTag("shorts_factory_screen"),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            StudioSectionHeader(
                title = if (isHindi) "यूट्यूब शॉर्ट्स फैक्ट्री" else "YouTube Shorts Factory",
                subtitle = if (isHindi) "5 वायरल शॉर्ट्स हुक्स, कैप्शन्स व सीन आइडियाज" else "Generate 5 High-Retention Viral Shorts from Your Music"
            )
        }

        // Input Form Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isHindi) "सॉन्ग / वीडियो इनपुट" else "Source Video / Song Info",
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Existing Video Title
                    OutlinedTextField(
                        value = videoTitle,
                        onValueChange = { viewModel.shortsVideoTitle.value = it },
                        label = { Text("Existing Video Title") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_shorts_title"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AiCyan,
                            unfocusedBorderColor = StudioBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Song lyrics or description
                    OutlinedTextField(
                        value = lyricsDesc,
                        onValueChange = { viewModel.shortsLyricsDesc.value = it },
                        label = { Text("Key Song Lyrics / Catchy Hook Line") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AiCyan,
                            unfocusedBorderColor = StudioBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Video Topic
                    OutlinedTextField(
                        value = topic,
                        onValueChange = { viewModel.shortsTopic.value = it },
                        label = { Text("Shorts Angle / Focus (e.g. Studio BTS, Acoustic Hook, Reaction)") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AiCyan,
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
                text = if (isHindi) "5 वायरल शॉर्ट्स आइडियाज जनरेट करें" else "Generate 5 Viral Shorts Ideas",
                onClick = { viewModel.generateShorts() },
                isLoading = isGenerating,
                icon = Icons.Default.ElectricBolt,
                modifier = Modifier.testTag("generate_shorts_btn")
            )
        }

        // Generated Shorts Cards
        if (shortsIdeas.isNotEmpty()) {
            item {
                Text(
                    text = if (isHindi) "जनरेट किए गए शॉर्ट्स (${shortsIdeas.size})" else "Viral Shorts Concepts (${shortsIdeas.size})",
                    color = GoldAccent,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            itemsIndexed(shortsIdeas) { index, short ->
                ShortCard(
                    index = index + 1,
                    short = short,
                    onCopy = {
                        val text = """
                            Short Title: ${short.shortTitle}
                            Viral Hook (0-3s): ${short.hook}
                            Caption: ${short.caption}
                            Hashtags: ${short.hashtags.joinToString(" ")}
                            Duration: ${short.suggestedDuration}
                            Scene Idea: ${short.sceneIdea}
                        """.trimIndent()
                        clipboard.setText(AnnotatedString(text))
                        viewModel.showMessage("Short #${index + 1} script copied to clipboard!")
                    },
                    onAddToCalendar = {
                        viewModel.addShortToCalendar(short)
                    }
                )
            }
        }
    }
}

@Composable
fun ShortCard(
    index: Int,
    short: ShortIdea,
    onCopy: () -> Unit,
    onAddToCalendar: () -> Unit
) {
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
                            .background(YtRed),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "$index", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = short.shortTitle,
                        color = TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = StudioCardElevated
                ) {
                    Text(
                        text = "⏱️ ${short.suggestedDuration}",
                        color = GoldAccent,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Hook Box (Highlighted)
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = YtRed.copy(alpha = 0.12f),
                border = androidx.compose.foundation.BorderStroke(1.dp, YtRed.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(text = "⚡ Viral Hook (First 0-3 Seconds):", color = YtRed, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = short.hook, color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Scene Idea
            Column {
                Text(text = "🎬 Visual Scene Direction:", color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = short.sceneIdea, color = TextSecondary, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Caption & Hashtags
            Column {
                Text(text = "📝 Caption:", color = AiCyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = short.caption, color = TextSecondary, fontSize = 11.sp)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = short.hashtags.joinToString(" "), color = AiCyan, fontSize = 11.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onCopy,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorderLight),
                    modifier = Modifier.weight(1f).height(34.dp)
                ) {
                    Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Copy Script", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }

                Button(
                    onClick = onAddToCalendar,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = StudioDarkBg),
                    modifier = Modifier.weight(1f).height(34.dp)
                ) {
                    Icon(imageVector = Icons.Default.CalendarMonth, contentDescription = null, tint = StudioDarkBg, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add to Calendar", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
