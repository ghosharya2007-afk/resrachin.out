package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ScholarlyColorScheme =
  lightColorScheme(
    primary = PrimaryTerracotta,
    onPrimary = OnPrimary,
    primaryContainer = SurfaceContainerHigh,
    onPrimaryContainer = PrimaryTerracotta,
    secondary = SecondaryColor,
    onSecondary = OnPrimary,
    secondaryContainer = SecondaryContainer,
    onSecondaryContainer = OnSecondaryContainer,
    tertiary = TertiaryColor,
    background = SurfaceCanvas,
    onBackground = OnSurface,
    surface = SurfaceDefault,
    onSurface = OnSurface,
    surfaceVariant = SurfaceContainerHigh,
    onSurfaceVariant = OnSurfaceVariant,
    outline = OutlineColor,
    outlineVariant = OutlineVariant
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false,
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  MaterialTheme(
    colorScheme = ScholarlyColorScheme,
    typography = Typography,
    content = content
  )
}

