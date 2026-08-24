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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.model.ChannelInfo
import com.example.model.VideoItem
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
import com.example.ui.viewmodel.AppNavigationScreen
import com.example.ui.viewmodel.YouTubeManagerViewModel

@Composable
fun DashboardScreen(
    viewModel: YouTubeManagerViewModel,
    modifier: Modifier = Modifier
) {
    val channelInfo by viewModel.channelInfo.collectAsStateWithLifecycle()
    val recentVideos by viewModel.recentVideos.collectAsStateWithLifecycle()
    val scheduledVideos by viewModel.scheduledVideos.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiUi.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(StudioDarkBg)
            .padding(horizontal = 16.dp)
            .testTag("dashboard_screen"),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Channel Hero Banner
        item {
            ChannelHeroCard(
                channelInfo = channelInfo,
                isHindi = isHindi,
                onUploadClick = { viewModel.navigateTo(AppNavigationScreen.UPLOAD_VIDEO) },
                onSeoClick = { viewModel.navigateTo(AppNavigationScreen.AI_SEO) }
            )
        }

        // Quick AI Action Shortcuts
        item {
            QuickActionsRow(
                isHindi = isHindi,
                onNavigate = { screen -> viewModel.navigateTo(screen) }
            )
        }

        // Stat Grid
        item {
            Text(
                text = if (isHindi) "चैनल मुख्य मेट्रिक्स" else "Key Channel Metrics",
                color = TextPrimary,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StudioStatCard(
                        title = if (isHindi) "कुल सब्सक्राइबर्स" else "Subscribers",
                        value = channelInfo.subscriberCount,
                        subValue = channelInfo.subscriberGrowth7Days,
                        icon = Icons.Default.People,
                        accentColor = YtRed,
                        isPositive = true,
                        modifier = Modifier.weight(1f)
                    )
                    StudioStatCard(
                        title = if (isHindi) "कुल व्यूज" else "Total Views",
                        value = channelInfo.totalViews,
                        subValue = channelInfo.viewsLast7Days,
                        icon = Icons.Default.Visibility,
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
                        value = channelInfo.watchTime,
                        subValue = "+15.0% this month",
                        icon = Icons.Default.AccessTime,
                        accentColor = AiCyan,
                        isPositive = true,
                        modifier = Modifier.weight(1f)
                    )
                    StudioStatCard(
                        title = if (isHindi) "कुल वीडियो" else "Total Videos",
                        value = "${channelInfo.videoCount}",
                        subValue = "186 Public Releases",
                        icon = Icons.Default.Movie,
                        accentColor = AiPurple,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // AI Growth Recommendation Banner
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = StudioCardElevated),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(GoldAccent.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "AI Tip",
                            tint = GoldAccent,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isHindi) "एआई ग्रोथ टिप • मिलन जादम प्रजेंट्स" else "AI Growth Tip • MILAN JADAM PRESENTS",
                            color = GoldAccent,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (isHindi)
                                "शॉर्ट्स-टू-लॉन्गफॉर्म म्यूजिक फनल से 48 घंटे के भीतर व्यूज में 42% का उछाल देखने को मिल रहा है। 'Chandaniya' के लिए शॉर्ट्स बनाएं!"
                            else
                                "Shorts-to-Longform acoustic funnel is spiking first 48h video velocity by +42%. Create viral snippets in Shorts Factory!",
                            color = TextPrimary,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        // Scheduled Videos Section
        if (scheduledVideos.isNotEmpty()) {
            item {
                StudioSectionHeader(
                    title = if (isHindi) "शेड्यूल किए गए वीडियो (${scheduledVideos.size})" else "Scheduled Videos (${scheduledVideos.size})",
                    subtitle = if (isHindi) "यूट्यूब एपीआई द्वारा ऑटो-पब्लिश" else "Auto-publishing via YouTube Data API"
                )
            }
            items(scheduledVideos) { video ->
                ScheduledVideoCard(video = video, isHindi = isHindi)
            }
        }

        // Recent Videos Section
        item {
            StudioSectionHeader(
                title = if (isHindi) "हाल ही के वीडियो" else "Recent Releases",
                subtitle = if (isHindi) "लाइव चैनल परफॉर्मेंस" else "Live Channel Performance",
                actionLabel = if (isHindi) "सभी देखें" else "View All",
                onActionClick = { viewModel.navigateTo(AppNavigationScreen.ANALYTICS) }
            )
        }

        items(recentVideos) { video ->
            RecentVideoCard(
                video = video,
                isHindi = isHindi,
                onSeoClick = {
                    viewModel.seoSongName.value = video.title
                    viewModel.navigateTo(AppNavigationScreen.AI_SEO)
                }
            )
        }
    }
}

@Composable
fun ChannelHeroCard(
    channelInfo: ChannelInfo,
    isHindi: Boolean,
    onUploadClick: () -> Unit,
    onSeoClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = StudioCardBg),
        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            // Banner Backdrop
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFF200305), Color(0xFF38080C), Color(0xFF140822))
                        )
                    )
            ) {
                // Background Banner Asset if available
                Image(
                    painter = painterResource(id = R.drawable.milan_channel_banner),
                    contentDescription = "Channel Banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Overlay gradient for high contrast
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xCC09090C))
                            )
                        )
                )

                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(YtRed)
                            .border(2.dp, GoldAccent, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Channel Icon",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = channelInfo.channelName,
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Verified",
                                tint = GoldAccent,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            text = "${channelInfo.handle} • ${channelInfo.subscriberCount} Subscribers",
                            color = GoldAccent,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Connection Status & Quick Action Buttons
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(SuccessGreen)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = channelInfo.connectionStatus,
                            color = SuccessGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Text(
                        text = channelInfo.lastSynced,
                        color = TextMuted,
                        fontSize = 10.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onUploadClick,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = YtRed),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(imageVector = Icons.Default.CloudUpload, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isHindi) "वीडियो अपलोड" else "Upload Video",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = onSeoClick,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AiCyan),
                        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorderLight),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = AiCyan, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isHindi) "एआई एसईओ" else "AI SEO Pack",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun QuickActionsRow(
    isHindi: Boolean,
    onNavigate: (AppNavigationScreen) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        QuickActionItem(
            title = if (isHindi) "एआई वीडियो" else "AI Video",
            icon = Icons.Default.Movie,
            color = GoldAccent,
            onClick = { onNavigate(AppNavigationScreen.VIDEO_PROMPTS) },
            modifier = Modifier.weight(1f)
        )
        QuickActionItem(
            title = if (isHindi) "थंबनेल" else "Thumbnail",
            icon = Icons.Default.Image,
            color = Color(0xFFFFA726),
            onClick = { onNavigate(AppNavigationScreen.THUMBNAIL_STUDIO) },
            modifier = Modifier.weight(1f)
        )
        QuickActionItem(
            title = if (isHindi) "शॉर्ट्स" else "Shorts",
            icon = Icons.Default.ElectricBolt,
            color = AiCyan,
            onClick = { onNavigate(AppNavigationScreen.SHORTS_FACTORY) },
            modifier = Modifier.weight(1f)
        )
        QuickActionItem(
            title = if (isHindi) "कैलेंडर" else "Calendar",
            icon = Icons.Default.Schedule,
            color = AiPurple,
            onClick = { onNavigate(AppNavigationScreen.CONTENT_CALENDAR) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun QuickActionItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = StudioCardBg,
        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
        modifier = modifier.clickable { onClick() }
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = title, tint = color, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun ScheduledVideoCard(video: VideoItem, isHindi: Boolean) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = StudioCardElevated),
        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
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
                    .background(YtRed.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = Icons.Default.Schedule, contentDescription = "Scheduled", tint = YtRed, modifier = Modifier.size(24.dp))
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = video.title,
                    color = TextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "📅 ${video.scheduledTime}",
                        color = GoldAccent,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = YtRed.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = if (isHindi) "शेड्यूल्ड" else "Scheduled",
                            color = YtRed,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RecentVideoCard(
    video: VideoItem,
    isHindi: Boolean,
    onSeoClick: () -> Unit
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
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 72.dp, height = 48.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF280A0A), Color(0xFF451010))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Thumbnail",
                        tint = YtRed,
                        modifier = Modifier.size(24.dp)
                    )
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(2.dp)
                            .background(Color.Black.copy(alpha = 0.8f), RoundedCornerShape(2.dp))
                            .padding(horizontal = 2.dp)
                    ) {
                        Text(text = video.duration, color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = video.title,
                        color = TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${video.publishDate} • ${video.category}",
                        color = TextMuted,
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Metrics Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(StudioCardElevated)
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(
                        text = "👁️ ${video.views}",
                        color = TextPrimary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "👍 ${video.likes}",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                    Text(
                        text = "🎯 ${video.ctr} CTR",
                        color = SuccessGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "AI SEO ⚡",
                    color = AiCyan,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onSeoClick() }
                )
            }
        }
    }
}
