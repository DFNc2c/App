package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = MagicPink,
    onPrimary = Color.White,
    primaryContainer = MagicPinkSoft,
    onPrimaryContainer = MagicPinkDark,
    secondary = MagicGreen,
    onSecondary = Color.White,
    secondaryContainer = MagicGreenSoft,
    onSecondaryContainer = MagicGreenDark,
    tertiary = MagicSkyBlueDark,
    onTertiary = Color.White,
    tertiaryContainer = MagicSkyBlue,
    onTertiaryContainer = Color(0xFF1E3A6E),
    background = MagicBackgroundLight,
    onBackground = MagicTextDark,
    surface = MagicSurfaceLight,
    onSurface = MagicTextDark,
    surfaceVariant = Color(0xFFF9F4F6),
    onSurfaceVariant = MagicTextMedium,
    outline = MagicCardBorder,
    outlineVariant = Color(0xFFEFE8EC)
)

private val DarkColorScheme = darkColorScheme(
    primary = MagicPinkLight,
    onPrimary = Color(0xFF4A1028),
    primaryContainer = MagicPinkDark,
    onPrimaryContainer = MagicPinkSoft,
    secondary = MagicGreen,
    onSecondary = Color(0xFF00391A),
    secondaryContainer = MagicGreenDark,
    onSecondaryContainer = MagicGreenSoft,
    background = Color(0xFF1E171B),
    onBackground = Color(0xFFF0E5EB),
    surface = Color(0xFF272024),
    onSurface = Color(0xFFF0E5EB),
    surfaceVariant = Color(0xFF332A2F),
    onSurfaceVariant = Color(0xFFD4C2CB),
    outline = Color(0xFF4D3F47)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Keep signature pastel brand look by default
    content: @Composable () -> Unit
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
