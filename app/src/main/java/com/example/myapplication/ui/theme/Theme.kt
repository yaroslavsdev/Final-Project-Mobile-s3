package com.example.myapplication.ui.theme

import android.app.Activity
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

private val DarkColorScheme = darkColorScheme(
    primary = MainColor,
    secondary = BoxColor,
    tertiary = OptionColor,
    background = BackgroundColor,
    surface = OptionColor,
    surfaceVariant = BoxColor,
    onPrimary = BackgroundColor,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
    onSurfaceVariant = MainColor
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF6B4FA0),
    secondary = Color(0xFFE8DEF8),
    tertiary = Color(0xFFF3EDF7),
    background = Color(0xFFFAF8FF),
    surface = Color(0xFFF3EDF7),
    surfaceVariant = Color(0xFFE8DEF8),
    onPrimary = Color.White,
    onSecondary = Color(0xFF2B233C),
    onTertiary = Color(0xFF181424),
    onBackground = Color(0xFF181424),
    onSurface = Color(0xFF181424),
    onSurfaceVariant = Color(0xFF4A356A)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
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