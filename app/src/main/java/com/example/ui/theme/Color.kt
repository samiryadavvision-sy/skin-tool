package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Core Obsidian & Deep Purple Gaming Surfaces
val ObsidianBlack = Color(0xFF06060B)
val VoidPurple = Color(0xFF0D0A18)
val CardDarkPurple = Color(0xFF151026)
val CardElevatedPurple = Color(0xFF1E1638)
val SurfaceStrokePurple = Color(0xFF33245C)

// Neon Highlights
val NeonPurple = Color(0xFFA855F7)
val NeonVioletBright = Color(0xFFC084FC)
val ElectricBlue = Color(0xFF38BDF8)
val NeonCyan = Color(0xFF22D3EE)
val NeonMagenta = Color(0xFFEC4899)
val NeonEmerald = Color(0xFF10B981)
val NeonGold = Color(0xFFF59E0B)

// Text Colors (Dark)
val TextPrimaryDark = Color(0xFFF8FAFC)
val TextSecondaryDark = Color(0xFFB4A9D6)
val TextMutedDark = Color(0xFF7D71A3)

// Light Theme Complementary Palette
val LightLavenderBg = Color(0xFFF4F1FA)
val LightSurface = Color(0xFFFFFFFF)
val LightCardSurface = Color(0xFFEDE7F6)
val LightPrimaryPurple = Color(0xFF7E22CE)
val LightSecondaryBlue = Color(0xFF0284C7)
val TextPrimaryLight = Color(0xFF130E24)
val TextSecondaryLight = Color(0xFF4C3F72)

fun resolveAccentColor(key: String): Color =
  when (key.lowercase()) {
    "cyan" -> NeonCyan
    "blue" -> ElectricBlue
    "magenta" -> NeonMagenta
    "emerald" -> NeonEmerald
    "gold" -> NeonGold
    else -> NeonPurple
  }
