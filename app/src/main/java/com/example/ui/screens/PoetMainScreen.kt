package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.db.PoemEntity
import com.example.ui.PoetViewModel
import com.example.ui.components.PoetDetailDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PoetMainScreen(
    viewModel: PoetViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val allPoems by viewModel.allPoems.collectAsStateWithLifecycle()
    val favoritePoems by viewModel.favoritePoems.collectAsStateWithLifecycle()

    var detailPoem by remember { mutableStateOf<PoemEntity?>(null) }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(50.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = "Poet",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = "Poet",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = (-0.5).sp
                                )
                            )
                            Text(
                                text = "Ordinary thoughts into extraordinary words",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontStyle = FontStyle.Italic,
                                    fontFamily = FontFamily.Serif
                                )
                            )
                        }
                    }

                    // Quick Top-Bar Feeling Lucky Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primaryContainer,
                                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.8f)
                                    )
                                )
                            )
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                                RoundedCornerShape(50.dp)
                            )
                            .clickable { viewModel.feelingLucky() }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                            .testTag("topbar_feeling_lucky_button")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "🎲", fontSize = 14.sp)
                            Text(
                                text = "Lucky",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Navigation Tabs with Bold Typography pill styling
                ScrollableTabRow(
                    selectedTabIndex = uiState.selectedTab,
                    edgePadding = 0.dp,
                    containerColor = MaterialTheme.colorScheme.background,
                    contentColor = MaterialTheme.colorScheme.primary,
                    indicator = { tabPositions ->
                        if (uiState.selectedTab < tabPositions.size) {
                            TabRowDefaults.SecondaryIndicator(
                                modifier = Modifier.tabIndicatorOffset(tabPositions[uiState.selectedTab]),
                                color = MaterialTheme.colorScheme.primary,
                                height = 3.dp
                            )
                        }
                    },
                    divider = {}
                ) {
                    val tabs = listOf(
                        Triple("Forge", Icons.Default.Create, 0),
                        Triple("Keepsakes (${favoritePoems.size})", Icons.Default.Favorite, 1),
                        Triple("Chronicle (${allPoems.size})", Icons.Default.History, 2)
                    )

                    tabs.forEach { (title, icon, index) ->
                        Tab(
                            selected = uiState.selectedTab == index,
                            onClick = { viewModel.onTabSelected(index) },
                            text = {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = if (uiState.selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 13.sp
                                    )
                                )
                            },
                            icon = {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = title,
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            selectedContentColor = MaterialTheme.colorScheme.primary,
                            unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            modifier = Modifier.testTag("nav_tab_$index")
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (uiState.selectedTab) {
                0 -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        CreateTab(
                            uiState = uiState,
                            onInputChanged = { viewModel.onInputChanged(it) },
                            onStyleSelected = { viewModel.onStyleSelected(it) },
                            onCardThemeSelected = { viewModel.onCardThemeSelected(it) },
                            onTransmute = { viewModel.transmuteThought() },
                            onFeelingLucky = { viewModel.feelingLucky() },
                            onSelectInspiration = { viewModel.selectInspiration(it) },
                            onSelectEmotion = { viewModel.selectEmotion(it) },
                            onFavoriteToggle = { viewModel.toggleFavoriteCurrent() },
                            onCopy = {
                                uiState.currentPoem?.let { poem ->
                                    viewModel.copyToClipboard(context, poem.poeticProse)
                                }
                            },
                            onShare = {
                                uiState.currentPoem?.let { poem ->
                                    viewModel.sharePoem(context, poem)
                                }
                            },
                            onReadAloud = {
                                uiState.currentPoem?.let { poem ->
                                    viewModel.readAloud(poem.poeticProse, context)
                                }
                            },
                            onExpand = {
                                detailPoem = uiState.currentPoem
                            }
                        )
                    }
                }
                1 -> {
                    KeepsakesTab(
                        poems = favoritePoems,
                        searchQuery = uiState.searchQuery,
                        onSearchQueryChanged = { viewModel.onSearchQueryChanged(it) },
                        onFavoriteToggle = { viewModel.toggleFavoritePoem(it) },
                        onCopy = { viewModel.copyToClipboard(context, it) },
                        onShare = { viewModel.sharePoem(context, it) },
                        onReadAloud = { viewModel.readAloud(it, context) },
                        onExpand = { detailPoem = it },
                        onCardThemeSelected = { poemId, theme ->
                            viewModel.onCardThemeSelected(theme)
                        },
                        onGoToCreate = { viewModel.onTabSelected(0) },
                        isSpeaking = uiState.isSpeaking
                    )
                }
                2 -> {
                    ChronicleTab(
                        poems = allPoems,
                        searchQuery = uiState.searchQuery,
                        onSearchQueryChanged = { viewModel.onSearchQueryChanged(it) },
                        onPoemSelected = { viewModel.setCurrentPoem(it) },
                        onFavoriteToggle = { viewModel.toggleFavoritePoem(it) },
                        onDelete = { viewModel.deletePoem(it) }
                    )
                }
            }
        }
    }

    // Detail dialog if open
    detailPoem?.let { poem ->
        PoetDetailDialog(
            poem = poem,
            onDismiss = { detailPoem = null },
            onFavoriteToggle = {
                viewModel.toggleFavoritePoem(poem)
                detailPoem = poem.copy(isFavorite = !poem.isFavorite)
            },
            onCopy = { viewModel.copyToClipboard(context, poem.poeticProse) },
            onShare = { viewModel.sharePoem(context, poem) },
            onReadAloud = { viewModel.readAloud(poem.poeticProse, context) },
            isSpeaking = uiState.isSpeaking
        )
    }
}
