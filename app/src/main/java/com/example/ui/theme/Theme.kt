package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SanjogColorScheme = darkColorScheme(
  primary = HologramGreen,
  onPrimary = Color.Black,
  primaryContainer = Color(0xFF00381E),
  onPrimaryContainer = HologramGreen,
  secondary = FireOrange,
  onSecondary = Color.White,
  tertiary = CyberCyan,
  onTertiary = Color.Black,
  background = CyberDarkBackground,
  onBackground = TextPrimaryDark,
  surface = CyberDarkSurface,
  onSurface = TextPrimaryDark,
  surfaceVariant = CyberDarkSurfaceVariant,
  onSurfaceVariant = TextSecondaryDark
)

@Composable
fun SanjogTheme(
  content: @Composable () -> Unit
) {
  MaterialTheme(
    colorScheme = SanjogColorScheme,
    typography = Typography,
    content = content
  )
}

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit
) {
  SanjogTheme(content = content)
}
