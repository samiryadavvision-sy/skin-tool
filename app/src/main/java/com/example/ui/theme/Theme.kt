package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class EliteExtraColors(
  val isDark: Boolean,
  val cardGradientStart: Color,
  val cardGradientEnd: Color,
  val subtleBorder: Color,
  val neonPurple: Color,
  val electricBlue: Color,
  val navBarBackground: Color
)

val LocalEliteColors = staticCompositionLocalOf {
  EliteExtraColors(
    isDark = true,
    cardGradientStart = CardElevatedPurple,
    cardGradientEnd = CardDarkPurple,
    subtleBorder = SurfaceStrokePurple,
    neonPurple = NeonPurple,
    electricBlue = ElectricBlue,
    navBarBackground = VoidPurple
  )
}

private val EliteDarkColorScheme = darkColorScheme(
  primary = NeonPurple,
  onPrimary = Color.White,
  primaryContainer = Color(0xFF3B1A6E),
  onPrimaryContainer = NeonVioletBright,
  secondary = ElectricBlue,
  onSecondary = Color(0xFF041421),
  secondaryContainer = Color(0xFF103452),
  onSecondaryContainer = NeonCyan,
  tertiary = NeonMagenta,
  onTertiary = Color.White,
  background = ObsidianBlack,
  onBackground = TextPrimaryDark,
  surface = VoidPurple,
  onSurface = TextPrimaryDark,
  surfaceVariant = CardDarkPurple,
  onSurfaceVariant = TextSecondaryDark,
  surfaceContainer = CardDarkPurple,
  surfaceContainerHigh = CardElevatedPurple,
  outline = SurfaceStrokePurple,
  outlineVariant = Color(0xFF261C45)
)

private val EliteLightColorScheme = lightColorScheme(
  primary = LightPrimaryPurple,
  onPrimary = Color.White,
  primaryContainer = Color(0xFFE9D5FF),
  onPrimaryContainer = Color(0xFF3B0764),
  secondary = LightSecondaryBlue,
  onSecondary = Color.White,
  secondaryContainer = Color(0xFFE0F2FE),
  onSecondaryContainer = Color(0xFF0C4A6E),
  tertiary = Color(0xFFBE185D),
  onTertiary = Color.White,
  background = LightLavenderBg,
  onBackground = TextPrimaryLight,
  surface = LightSurface,
  onSurface = TextPrimaryLight,
  surfaceVariant = LightCardSurface,
  onSurfaceVariant = TextSecondaryLight,
  surfaceContainer = LightSurface,
  surfaceContainerHigh = LightCardSurface,
  outline = Color(0xFFC4B5FD),
  outlineVariant = Color(0xFFDDD6FE)
)

val EliteShapes = Shapes(
  small = RoundedCornerShape(10.dp),
  medium = RoundedCornerShape(18.dp),
  large = RoundedCornerShape(24.dp),
  extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun EliteSkinToolTheme(
  darkTheme: Boolean = true,
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) EliteDarkColorScheme else EliteLightColorScheme
  val extraColors = if (darkTheme) {
    EliteExtraColors(
      isDark = true,
      cardGradientStart = CardElevatedPurple,
      cardGradientEnd = CardDarkPurple,
      subtleBorder = SurfaceStrokePurple,
      neonPurple = NeonPurple,
      electricBlue = ElectricBlue,
      navBarBackground = VoidPurple
    )
  } else {
    EliteExtraColors(
      isDark = false,
      cardGradientStart = LightSurface,
      cardGradientEnd = LightCardSurface,
      subtleBorder = Color(0xFFC4B5FD),
      neonPurple = LightPrimaryPurple,
      electricBlue = LightSecondaryBlue,
      navBarBackground = LightSurface
    )
  }

  CompositionLocalProvider(LocalEliteColors provides extraColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = EliteTypography,
      shapes = EliteShapes,
      content = content
    )
  }
}
