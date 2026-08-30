package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = MulberryPrimaryDark,
    onPrimary = MulberryOnPrimaryDark,
    primaryContainer = MulberryPrimaryContainerDark,
    onPrimaryContainer = MulberryOnPrimaryContainerDark,
    secondary = PlumSecondaryDark,
    onSecondary = PlumOnSecondaryDark,
    secondaryContainer = PlumSecondaryContainerDark,
    onSecondaryContainer = PlumOnSecondaryContainerDark,
    tertiary = RoseGoldTertiaryDark,
    onTertiary = RoseGoldOnTertiaryDark,
    tertiaryContainer = RoseGoldTertiaryContainerDark,
    onTertiaryContainer = RoseGoldOnTertiaryContainerDark,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline
)

private val LightColorScheme = lightColorScheme(
    primary = MulberryPrimaryLight,
    onPrimary = MulberryOnPrimaryLight,
    primaryContainer = MulberryPrimaryContainerLight,
    onPrimaryContainer = MulberryOnPrimaryContainerLight,
    secondary = PlumSecondaryLight,
    onSecondary = PlumOnSecondaryLight,
    secondaryContainer = PlumSecondaryContainerLight,
    onSecondaryContainer = PlumOnSecondaryContainerLight,
    tertiary = RoseGoldTertiaryLight,
    onTertiary = RoseGoldOnTertiaryLight,
    tertiaryContainer = RoseGoldTertiaryContainerLight,
    onTertiaryContainer = RoseGoldOnTertiaryContainerLight,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Preserve intentional Bold Typography styling
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
