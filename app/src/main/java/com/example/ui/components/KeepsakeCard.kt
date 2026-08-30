package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.PoemEntity
import com.example.ui.theme.BoldPoeticDisplayProseStyle
import com.example.ui.theme.CardPalettes

@Composable
fun KeepsakeCard(
    poem: PoemEntity,
    onFavoriteToggle: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onReadAloud: () -> Unit,
    onExpand: () -> Unit,
    onThemeChange: ((String) -> Unit)? = null,
    isSpeaking: Boolean = false,
    modifier: Modifier = Modifier
) {
    val palette = CardPalettes.getStyle(poem.cardTheme)
    var showThemePicker by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = if (isSpeaking) 1.2f else 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ttsPulse"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = palette.accentColor.copy(alpha = 0.2f)
            )
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.verticalGradient(palette.bgColors))
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    listOf(
                        palette.borderColor,
                        palette.accentColor.copy(alpha = 0.4f),
                        palette.borderColor
                    )
                ),
                shape = RoundedCornerShape(24.dp)
            )
            .padding(22.dp)
            .testTag("keepsake_card")
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Header Info & Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Style Mood Badge (Bold Typography pill)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(palette.pillBg)
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = poem.moodStyle.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = palette.accentColor,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.2.sp,
                            fontSize = 10.sp
                        )
                    )
                }

                // Card Theme & Expand Controls
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (onThemeChange != null) {
                        // Quick random aesthetic roll
                        IconButton(
                            onClick = {
                                val otherStyles = CardPalettes.allStyles.filter { it.name != poem.cardTheme }
                                val randomStyle = if (otherStyles.isNotEmpty()) otherStyles.random() else CardPalettes.allStyles.random()
                                onThemeChange.invoke(randomStyle.name)
                            },
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(palette.accentColor.copy(alpha = 0.08f))
                                .testTag("random_theme_button")
                        ) {
                            Text(
                                text = "🎲",
                                fontSize = 14.sp
                            )
                        }

                        IconButton(
                            onClick = { showThemePicker = !showThemePicker },
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(palette.accentColor.copy(alpha = 0.08f))
                                .testTag("card_theme_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Palette,
                                contentDescription = "Change Card Aesthetic",
                                tint = palette.accentColor,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    IconButton(
                        onClick = onExpand,
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(palette.accentColor.copy(alpha = 0.08f))
                            .testTag("expand_card_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Fullscreen,
                            contentDescription = "Full Screen View",
                            tint = palette.accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Theme picker expandable row
            AnimatedVisibility(visible = showThemePicker && onThemeChange != null) {
                Column(modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)) {
                    Text(
                        text = "CARD AESTHETIC",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = palette.accentColor,
                            letterSpacing = 1.2.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    ThemeSelectorRow(
                        selectedThemeName = poem.cardTheme,
                        onThemeSelected = {
                            onThemeChange?.invoke(it)
                            showThemePicker = false
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Section 1: Bold Original Thought Bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 3.dp, height = 13.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .background(palette.accentColor)
                )
                Text(
                    text = "ORIGINAL THOUGHT",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = palette.accentColor.copy(alpha = 0.8f),
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "“${poem.originalInput}”",
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = palette.textColor.copy(alpha = 0.85f),
                    fontStyle = FontStyle.Italic,
                    fontFamily = FontFamily.Serif,
                    fontSize = 17.sp,
                    lineHeight = 24.sp
                ),
                modifier = Modifier.padding(start = 2.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Section 2: Bold Poetic Translation Bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 3.dp, height = 13.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .background(palette.accentColor)
                )
                Text(
                    text = "POETIC TRANSLATION",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = palette.accentColor.copy(alpha = 0.8f),
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Bold Typography Display Prose Body
            Text(
                text = poem.poeticProse,
                style = BoldPoeticDisplayProseStyle.copy(
                    color = palette.textColor,
                    fontSize = 22.sp,
                    lineHeight = 32.sp
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 2.dp, end = 2.dp)
                    .testTag("poetic_prose_text")
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Action Row: Pill styled buttons matching Bold Typography design
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Read aloud / recite pill button
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .clickable { onReadAloud() }
                        .background(
                            if (isSpeaking) palette.accentColor
                            else palette.pillBg
                        )
                        .border(
                            1.dp,
                            if (isSpeaking) palette.accentColor else palette.borderColor,
                            RoundedCornerShape(50.dp)
                        )
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                        .testTag("tts_recite_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Read Aloud",
                        tint = if (isSpeaking) MaterialTheme.colorScheme.onPrimary else palette.accentColor,
                        modifier = Modifier
                            .size(16.dp)
                            .then(if (isSpeaking) Modifier.scale(pulseScale) else Modifier)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isSpeaking) "Reciting..." else "Recite",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = if (isSpeaking) MaterialTheme.colorScheme.onPrimary else palette.accentColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    )
                }

                // Copy, Share, Favorite pill actions
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Copy
                    IconButton(
                        onClick = onCopy,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(palette.pillBg)
                            .testTag("copy_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = "Copy Verse",
                            tint = palette.textColor.copy(alpha = 0.85f),
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    // Share
                    IconButton(
                        onClick = onShare,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(palette.pillBg)
                            .testTag("share_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Share Verse",
                            tint = palette.textColor.copy(alpha = 0.85f),
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    // Favorite
                    IconButton(
                        onClick = onFavoriteToggle,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(
                                if (poem.isFavorite) palette.accentColor
                                else palette.pillBg
                            )
                            .testTag("favorite_button")
                    ) {
                        Icon(
                            imageVector = if (poem.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = if (poem.isFavorite) "Remove from Keepsakes" else "Save to Keepsakes",
                            tint = if (poem.isFavorite) MaterialTheme.colorScheme.onPrimary else palette.textColor.copy(alpha = 0.85f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
