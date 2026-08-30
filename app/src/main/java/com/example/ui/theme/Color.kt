package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Bold Typography Theme: Mulberry Rose, Blush Blossom, & Deep Charcoal Burgundy
val MulberryPrimaryLight = Color(0xFF8D4F63)
val MulberryOnPrimaryLight = Color(0xFFFFFFFF)
val MulberryPrimaryContainerLight = Color(0xFFFFD8E4)
val MulberryOnPrimaryContainerLight = Color(0xFF370B1E)

val MulberryPrimaryDark = Color(0xFFFFB0C8)
val MulberryOnPrimaryDark = Color(0xFF542234)
val MulberryPrimaryContainerDark = Color(0xFF70384B)
val MulberryOnPrimaryContainerDark = Color(0xFFFFD8E4)

// Secondary Velvet Wine & Plum Slate
val PlumSecondaryLight = Color(0xFF74565F)
val PlumOnSecondaryLight = Color(0xFFFFFFFF)
val PlumSecondaryContainerLight = Color(0xFFFFD9E2)
val PlumOnSecondaryContainerLight = Color(0xFF2B151C)

val PlumSecondaryDark = Color(0xFFE2BDC6)
val PlumOnSecondaryDark = Color(0xFF422931)
val PlumSecondaryContainerDark = Color(0xFF5A3F47)
val PlumOnSecondaryContainerDark = Color(0xFFFFD9E2)

// Tertiary Warm Caramel & Rose Gold
val RoseGoldTertiaryLight = Color(0xFF7C5635)
val RoseGoldOnTertiaryLight = Color(0xFFFFFFFF)
val RoseGoldTertiaryContainerLight = Color(0xFFFFDCC1)
val RoseGoldOnTertiaryContainerLight = Color(0xFF2E1500)

val RoseGoldTertiaryDark = Color(0xFFEFBD94)
val RoseGoldOnTertiaryDark = Color(0xFF472A0C)
val RoseGoldTertiaryContainerDark = Color(0xFF613F1F)
val RoseGoldOnTertiaryContainerDark = Color(0xFFFFDCC1)

// Neutral & Backgrounds with Soft Warm Blush
val DarkBackground = Color(0xFF1B1115)
val DarkSurface = Color(0xFF23181D)
val DarkSurfaceVariant = Color(0xFF33242B)
val DarkOnBackground = Color(0xFFF0DEE3)
val DarkOnSurface = Color(0xFFF0DEE3)
val DarkOnSurfaceVariant = Color(0xFFD4C2C7)
val DarkOutline = Color(0xFF53434A)

val LightBackground = Color(0xFFFFF7F9)
val LightSurface = Color(0xFFFFF0F3)
val LightSurfaceVariant = Color(0xFFF4E3E8)
val LightOnBackground = Color(0xFF1D1B20)
val LightOnSurface = Color(0xFF201A1B)
val LightOnSurfaceVariant = Color(0xFF4F4447)
val LightOutline = Color(0xFFE9E0EB)

// Card Themes styled with Bold Typography aesthetics
object CardPalettes {
    data class CardStyleColors(
        val name: String,
        val bgColors: List<Color>,
        val textColor: Color,
        val accentColor: Color,
        val quoteColor: Color,
        val borderColor: Color,
        val pillBg: Color = Color(0x33FFFFFF)
    )

    val MulberryMuse = CardStyleColors(
        name = "Mulberry Muse",
        bgColors = listOf(Color(0xFFFFF5F7), Color(0xFFFFE8EF)),
        textColor = Color(0xFF201A1B),
        accentColor = Color(0xFF8D4F63),
        quoteColor = Color(0x338D4F63),
        borderColor = Color(0x4D8D4F63),
        pillBg = Color(0xFFFFD8E4)
    )

    val VelvetPlum = CardStyleColors(
        name = "Velvet Plum",
        bgColors = listOf(Color(0xFF24151B), Color(0xFF381D28)),
        textColor = Color(0xFFFFF0F4),
        accentColor = Color(0xFFFFB0C8),
        quoteColor = Color(0x4DFFB0C8),
        borderColor = Color(0x40FFB0C8),
        pillBg = Color(0x33FFB0C8)
    )

    val RoseDusk = CardStyleColors(
        name = "Rose Dusk",
        bgColors = listOf(Color(0xFFFFF8F5), Color(0xFFFFEFE9)),
        textColor = Color(0xFF2A1C16),
        accentColor = Color(0xFF9E4738),
        quoteColor = Color(0x339E4738),
        borderColor = Color(0x409E4738),
        pillBg = Color(0xFFFFDACF)
    )

    val Starlight = CardStyleColors(
        name = "Starlight",
        bgColors = listOf(Color(0xFF121826), Color(0xFF1E2638)),
        textColor = Color(0xFFF8FAFC),
        accentColor = Color(0xFFF9B1C8),
        quoteColor = Color(0x4DF9B1C8),
        borderColor = Color(0x33F9B1C8),
        pillBg = Color(0x26F9B1C8)
    )

    val Parchment = CardStyleColors(
        name = "Parchment",
        bgColors = listOf(Color(0xFFFAF6EE), Color(0xFFF2ECE0)),
        textColor = Color(0xFF26211C),
        accentColor = Color(0xFF7A4A28),
        quoteColor = Color(0x337A4A28),
        borderColor = Color(0x407A4A28),
        pillBg = Color(0xFFEADDCB)
    )

    val allStyles = listOf(MulberryMuse, VelvetPlum, RoseDusk, Starlight, Parchment)

    fun getStyle(name: String): CardStyleColors {
        return allStyles.find { it.name.equals(name, ignoreCase = true) } ?: MulberryMuse
    }
}
