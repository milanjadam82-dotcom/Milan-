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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Reply
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.CommentCategory
import com.example.model.CommentItem
import com.example.ui.components.StudioSectionHeader
import com.example.ui.theme.AiCyan
import com.example.ui.theme.ErrorRed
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
fun CommentsScreen(
    viewModel: YouTubeManagerViewModel,
    modifier: Modifier = Modifier
) {
    val comments by viewModel.comments.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCommentCategory.collectAsStateWithLifecycle()
    val activeComment by viewModel.activeReplyingComment.collectAsStateWithLifecycle()
    val replyText by viewModel.replyInputText.collectAsStateWithLifecycle()
    val isGeneratingReply by viewModel.isGeneratingReply.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiUi.collectAsStateWithLifecycle()

    val filteredList = if (selectedCategory == CommentCategory.ALL) {
        comments
    } else {
        comments.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(StudioDarkBg)
            .padding(horizontal = 16.dp)
            .testTag("comments_screen"),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            StudioSectionHeader(
                title = if (isHindi) "कमेंट मैनेजमेंट व एआई रिप्लाई" else "Comment Manager & AI Smart Replies",
                subtitle = if (isHindi) "यूट्यूब वीडियोज के कमेंट्स को कैटेगराइज करें व जवाब दें" else "Categorize Sentiment & Respond to Fans as MILAN JADAM PRESENTS"
            )
        }

        // Category Filter Tabs
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                CommentCategory.values().forEach { category ->
                    val isSelected = selectedCategory == category
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) YtRed else StudioCardBg,
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) YtRed else StudioBorder),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { viewModel.filterComments(category) }
                    ) {
                        Text(
                            text = category.name.lowercase().replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() },
                            color = if (isSelected) Color.White else TextPrimary,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 6.dp, horizontal = 2.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }

        // Comments List
        items(filteredList, key = { it.id }) { comment ->
            CommentCard(
                comment = comment,
                onOpenReply = { viewModel.openReplyDialog(comment) },
                onQuickAiReply = {
                    viewModel.openReplyDialog(comment)
                    viewModel.generateAiReply(comment)
                }
            )
        }
    }

    // Modal Reply Dialog (Ensures explicit user confirmation before posting)
    if (activeComment != null) {
        val comment = activeComment!!
        AlertDialog(
            onDismissRequest = { viewModel.closeReplyDialog() },
            containerColor = StudioDarkBg,
            title = {
                Text(
                    text = "Reply to @${comment.authorHandle}",
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Original Comment Box
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = StudioCardBg,
                        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(text = comment.authorName, color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(text = comment.text, color = TextPrimary, fontSize = 12.sp)
                        }
                    }

                    // AI Suggestion Trigger
                    OutlinedButton(
                        onClick = { viewModel.generateAiReply(comment) },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AiCyan),
                        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorderLight),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (isGeneratingReply) {
                            CircularProgressIndicator(color = AiCyan, modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Gemini generating reply...", fontSize = 12.sp)
                        } else {
                            Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = AiCyan, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Generate AI Creator Reply (Hindi/English)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Edit Reply Input
                    OutlinedTextField(
                        value = replyText,
                        onValueChange = { viewModel.setReplyText(it) },
                        label = { Text("Your Reply (@MilanJadamPresents)") },
                        minLines = 3,
                        maxLines = 6,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = YtRed,
                            unfocusedBorderColor = StudioBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.postReplyNow() },
                    colors = ButtonDefaults.buttonColors(containerColor = YtRed),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(imageVector = Icons.Default.Send, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Post Reply")
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { viewModel.closeReplyDialog() },
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Cancel", color = TextSecondary)
                }
            }
        )
    }
}

@Composable
fun CommentCard(
    comment: CommentItem,
    onOpenReply: () -> Unit,
    onQuickAiReply: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = StudioCardBg),
        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Author & Sentiment Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(StudioCardElevated),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(text = comment.authorName, color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text(text = "${comment.authorHandle} • ${comment.timeAgo}", color = TextMuted, fontSize = 10.sp)
                    }
                }

                // Category Badge
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = when (comment.category) {
                        CommentCategory.POSITIVE -> SuccessGreen.copy(alpha = 0.15f)
                        CommentCategory.QUESTION -> AiCyan.copy(alpha = 0.15f)
                        CommentCategory.FEEDBACK -> GoldAccent.copy(alpha = 0.15f)
                        CommentCategory.SPAM -> ErrorRed.copy(alpha = 0.15f)
                        CommentCategory.ALL -> StudioCardElevated
                    }
                ) {
                    Text(
                        text = comment.category.name,
                        color = when (comment.category) {
                            CommentCategory.POSITIVE -> SuccessGreen
                            CommentCategory.QUESTION -> AiCyan
                            CommentCategory.FEEDBACK -> GoldAccent
                            CommentCategory.SPAM -> ErrorRed
                            CommentCategory.ALL -> TextSecondary
                        },
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Comment Body
            Text(
                text = comment.text,
                color = TextPrimary,
                fontSize = 13.sp,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Video Reference
            Text(
                text = "On: ${comment.videoTitle}",
                color = TextMuted,
                fontSize = 10.sp
            )

            // If already replied
            if (comment.isReplyPosted && comment.replyText != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = StudioCardElevated,
                    border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(text = "MILAN JADAM PRESENTS (Replied):", color = GoldAccent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(text = comment.replyText, color = TextPrimary, fontSize = 11.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Actions Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.ThumbUp, contentDescription = null, tint = TextMuted, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "${comment.likes}", color = TextMuted, fontSize = 11.sp)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onQuickAiReply,
                        shape = RoundedCornerShape(6.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AiCyan),
                        border = androidx.compose.foundation.BorderStroke(1.dp, StudioBorderLight),
                        modifier = Modifier.height(30.dp)
                    ) {
                        Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = AiCyan, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("AI Draft", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = onOpenReply,
                        shape = RoundedCornerShape(6.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = YtRed),
                        modifier = Modifier.height(30.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Reply, contentDescription = null, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (comment.isReplyPosted) "Edit Reply" else "Reply", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
