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
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.AiActionButton
import com.example.ui.components.StudioSectionHeader
import com.example.ui.components.StudioStatCard
import com.example.ui.theme.AiCyan
import com.example.ui.theme.AiPurple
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
fun AnalyticsScreen(
    viewModel: YouTubeManagerViewModel,
    modifier: Modifier = Modifier
) {
    val analyticsData by viewModel.analyticsData.collectAsStateWithLifecycle()
    val period by viewModel.analyticsPeriod.collectAsStateWithLifecycle()
    val auditText by viewModel.aiAuditText.collectAsStateWithLifecycle()
    val isAnalyzing by viewModel.isAnalyzingChannel.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiUi.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(StudioDarkBg)
            .padding(horizontal = 16.dp)
            .testTag("analytics_screen"),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            StudioSectionHeader(
                title = if (isHindi) "चैनल एनालिटिक्स" else "Channel Analytics & Intelligence",
                subtitle = if (isHindi) "MILAN JADAM PRESENTS • यूट्यूब डेटा एपीआई" else "MILAN JADAM PRESENTS • YouTube Data API"
            )
        }

        // Period Filter Bar (7d, 28d, 90d)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    "7d" to if (isHindi) "पिछले 7 दिन" else "Last 7 Days",
                    "28d" to if (isHindi) "पिछले 28 दिन" else "Last 28 Days",
                    "90d" to if (isHindi) "पिछले 90 दिन" else "Last 90 Days"
                ).forEach { (key, label) ->
                    val isSelected = period == key
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) YtRed else StudioCardBg,
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) YtRed else StudioBorder),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { viewModel.setAnalyticsPeriod(key) }
                    ) {
                        Text(
                            text = label,
                            color = if (isSelected) Color.White else TextPrimary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }

        // Key Metric Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StudioStatCard(
                        title = if (isHindi) "व्यूज" else "Views",
                        value = analyticsData.views,
                        subValue = analyticsData.viewsChange,
                        icon = Icons.Default.Visibility,
                        accentColor = YtRed,
                        isPositive = true,
                        modifier = Modifier.weight(1f)
                    )
                    StudioStatCard(
                        title = if (isHindi) "सब्सक्राइबर्स" else "Subscribers",
                        value = analyticsData.subscribers,
                        subValue = analyticsData.subsChange,
                        icon = Icons.Default.People,
                        accentColor = GoldAccent,
                        isPositive = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StudioStatCard(
                        title = if (isHindi) "वॉच टाइम" else "Watch Time",
                        value = analyticsData.watchTime,
                        subValue = analyticsData.watchTimeChange,
                        icon = Icons.Default.AccessTime,
                        accentColor = AiCyan,
                        isPositive = true,
                        modifier = Modifier.weight(1f)
                    )
                    StudioStatCard(
                        title = if (isHindi) "क्लिक-थ्रू रेट" else "CTR",
                        value = analyticsData.ctr,
                        subValue = "Industry High (Avg 4-5%)",
                        icon = Icons.Default.TrendingUp,
                        accentColor = SuccessGreen,
                        isPositive = true,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Interactive Visual Performance Chart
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
                            text = if (isHindi) "दैनिक व्यूज ट्रेंड" else "Daily Views Performance Trend",
                            color = TextPrimary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = StudioCardElevated
                        ) {
                            Text(
                                text = "Peak: 52.4K / day",
                                color = GoldAccent,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Bar Chart Visualization
                    val maxVal = analyticsData.dailyViews.maxOrNull() ?: 1f
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                            .padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        analyticsData.dailyViews.forEachIndexed { idx, valItem ->
                            val heightFraction = (valItem / maxVal).coerceIn(0.1f, 1f)
                            val isMax = valItem == maxVal

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.65f)
                                        .fillMaxHeight(heightFraction)
                                        .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                        .background(
                                            if (isMax)
                                                Brush.verticalGradient(listOf(GoldAccent, YtRed))
                                            else
                                                Brush.verticalGradient(listOf(YtRed, Color(0xFF6E0D14)))
                                        )
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "D${idx + 1}",
                                    color = if (isMax) GoldAccent else TextMuted,
                                    fontSize = 9.sp,
                                    fontWeight = if (isMax) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }
        }

        // Secondary Metrics Row
        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(text = "Average View Duration", color = TextSecondary, fontSize = 11.sp)
                        Text(text = analyticsData.avgViewDuration, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                    Column {
                        Text(text = "Total Likes", color = TextSecondary, fontSize = 11.sp)
                        Text(text = analyticsData.likes, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                    Column {
                        Text(text = "Comments", color = TextSecondary, fontSize = 11.sp)
                        Text(text = analyticsData.comments, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Top Performing Video Showcase
        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = StudioCardElevated),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(GoldAccent.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(24.dp))
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "👑 Top Performing Video (${analyticsData.periodLabel})", color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = analyticsData.topVideoTitle, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "${analyticsData.topVideoViews} • ${analyticsData.topVideoCtr}", color = SuccessGreen, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        // AI Channel Audit Trigger
        item {
            AiActionButton(
                text = if (isHindi) "एआई चैनल ऑडिट व ग्रोथ स्ट्रैटेजी" else "Run AI Channel Growth Audit",
                onClick = { viewModel.runChannelAudit() },
                isLoading = isAnalyzing,
                icon = Icons.Default.AutoAwesome,
                modifier = Modifier.testTag("analyze_channel_btn")
            )
        }

        // Audit Results Display
        if (auditText != null) {
            item {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = StudioCardBg),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Gemini AI Channel Growth Audit Report",
                                color = GoldAccent,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = auditText!!,
                            color = TextPrimary,
                            fontSize = 12.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}
