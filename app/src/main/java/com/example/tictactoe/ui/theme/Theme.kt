package com.example.tictactoe.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

val BgColor = Color(0xFF0F172A)
val PanelBg = Color(0xFF1E293B)
val TextPrimary = Color(0xFFF8FAFC)
val TextSecondary = Color(0xFF94A3B8)
val AccentColor = Color(0xFF38BDF8)
val XColor = Color(0xFFEC4899)
val OColor = Color(0xFF2DD4BF)
val WinColor = Color(0xFF10B981)

val PremiumDarkColorScheme = darkColorScheme(
    background = BgColor,
    surface = PanelBg,
    onBackground = TextPrimary,
    onSurface = TextSecondary,
    primary = AccentColor,
    secondary = OColor,
    tertiary = XColor
)
