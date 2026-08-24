package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.GoogleOAuthDialog
import com.example.ui.components.StudioHeader
import com.example.ui.components.StudioNavTabs
import com.example.ui.components.getIconForScreen
import com.example.ui.screens.AiSeoScreen
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.CalendarScreen
import com.example.ui.screens.CommentsScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.ShortsFactoryScreen
import com.example.ui.screens.ThumbnailStudioScreen
import com.example.ui.screens.UploadVideoScreen
import com.example.ui.screens.VideoPromptStudioScreen
import com.example.ui.theme.MilanYtTheme
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioDarkBg
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.YtRed
import com.example.ui.viewmodel.AppNavigationScreen
import com.example.ui.viewmodel.YouTubeManagerViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: YouTubeManagerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MilanYtTheme {
                MainAppContent(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MainAppContent(viewModel: YouTubeManagerViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val channelInfo by viewModel.channelInfo.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiUi.collectAsStateWithLifecycle()
    val showAuthDialog by viewModel.showAuthDialog.collectAsStateWithLifecycle()
    val feedbackMessage by viewModel.userFeedbackMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(feedbackMessage) {
        feedbackMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearMessage()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = StudioDarkBg,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            StudioHeader(
                channelInfo = channelInfo,
                isHindi = isHindi,
                onToggleLanguage = { viewModel.toggleLanguage() },
                onConnectClick = { viewModel.openAuthDialog() }
            )
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(StudioDarkBg)
        ) {
            val isExpanded = maxWidth > 650.dp

            if (isExpanded) {
                // Wide / Tablet Layout: Side Navigation Rail + Content Area
                Row(modifier = Modifier.fillMaxSize()) {
                    NavigationRail(
                        containerColor = StudioDarkBg,
                        contentColor = TextPrimary,
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(80.dp)
                    ) {
                        AppNavigationScreen.values().forEach { screen ->
                            val isSelected = currentScreen == screen
                            NavigationRailItem(
                                selected = isSelected,
                                onClick = { viewModel.navigateTo(screen) },
                                icon = {
                                    androidx.compose.material3.Icon(
                                        imageVector = getIconForScreen(screen),
                                        contentDescription = screen.title
                                    )
                                },
                                label = {
                                    Text(
                                        text = if (isHindi) screen.hindiTitle else screen.title,
                                        fontSize = 9.sp,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = Color.White,
                                    indicatorColor = YtRed,
                                    unselectedIconColor = TextMuted,
                                    unselectedTextColor = TextMuted
                                )
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    ) {
                        ScreenRouter(currentScreen = currentScreen, viewModel = viewModel)
                    }
                }
            } else {
                // Mobile Portrait Layout: Top Nav Tabs + Screen Router
                Column(modifier = Modifier.fillMaxSize()) {
                    StudioNavTabs(
                        currentScreen = currentScreen,
                        onSelectScreen = { screen -> viewModel.navigateTo(screen) },
                        isHindi = isHindi
                    )

                    Box(modifier = Modifier.weight(1f)) {
                        ScreenRouter(currentScreen = currentScreen, viewModel = viewModel)
                    }
                }
            }
        }
    }

    // Google OAuth Dialog
    if (showAuthDialog) {
        GoogleOAuthDialog(
            channelInfo = channelInfo,
            onDismiss = { viewModel.closeAuthDialog() },
            onConnect = { email -> viewModel.connectYouTubeAccount(email) }
        )
    }
}

@Composable
fun ScreenRouter(
    currentScreen: AppNavigationScreen,
    viewModel: YouTubeManagerViewModel
) {
    when (currentScreen) {
        AppNavigationScreen.DASHBOARD -> DashboardScreen(viewModel = viewModel)
        AppNavigationScreen.VIDEO_PROMPTS -> VideoPromptStudioScreen(viewModel = viewModel)
        AppNavigationScreen.SHORTS_FACTORY -> ShortsFactoryScreen(viewModel = viewModel)
        AppNavigationScreen.THUMBNAIL_STUDIO -> ThumbnailStudioScreen(viewModel = viewModel)
        AppNavigationScreen.UPLOAD_VIDEO -> UploadVideoScreen(viewModel = viewModel)
        AppNavigationScreen.AI_SEO -> AiSeoScreen(viewModel = viewModel)
        AppNavigationScreen.ANALYTICS -> AnalyticsScreen(viewModel = viewModel)
        AppNavigationScreen.CONTENT_CALENDAR -> CalendarScreen(viewModel = viewModel)
        AppNavigationScreen.COMMENTS -> CommentsScreen(viewModel = viewModel)
        AppNavigationScreen.SETTINGS -> SettingsScreen(viewModel = viewModel)
    }
}
