package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

enum class ThemeMode {
  SYSTEM,
  LIGHT,
  DARK,
}

@Immutable
data class UnivoExtendedColors(
  val isDark: Boolean,
  val glassSurface: Color,
  val glassSurfaceStrong: Color,
  val glassBorder: Color,
  val glowBlue: Color,
  val glowPurple: Color,
  val glowCyan: Color,
  val success: Color,
  val successContainer: Color,
  val warning: Color,
  val warningContainer: Color,
  val infoContainer: Color,
  val brandGradient: Brush,
  val accentGradient: Brush,
  val subtleSurfaceGradient: Brush,
  val navBarBackground: Color,
  val hairlineDivider: Color,
)

private val DarkColorScheme =
  darkColorScheme(
    primary = UnivoElectricBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF0A2A5E),
    onPrimaryContainer = Color(0xFFCFE4FF),
    secondary = UnivoDeepPurple,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF281859),
    onSecondaryContainer = Color(0xFFE3D7FF),
    tertiary = UnivoCyan,
    onTertiary = Color(0xFF021922),
    tertiaryContainer = Color(0xFF063442),
    onTertiaryContainer = Color(0xFFBCEFFF),
    background = UnivoVoidBlack,
    onBackground = UnivoDarkTextPrimary,
    surface = UnivoObsidianSurface,
    onSurface = UnivoDarkTextPrimary,
    surfaceVariant = UnivoObsidianElevated,
    onSurfaceVariant = UnivoDarkTextSecondary,
    surfaceContainerLowest = UnivoVoidBlack,
    surfaceContainerLow = UnivoObsidianSurface,
    surfaceContainer = UnivoObsidianElevated,
    surfaceContainerHigh = UnivoObsidianHigh,
    surfaceContainerHighest = Color(0xFF212E4D),
    outline = UnivoDarkOutline,
    outlineVariant = Color(0xFF1A2640),
    error = UnivoErrorDark,
    onError = Color(0xFF330606),
    errorContainer = UnivoErrorContainerDark,
    onErrorContainer = Color(0xFFFFD8D8),
  )

private val LightColorScheme =
  lightColorScheme(
    primary = UnivoElectricBlueDeep,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCEBFF),
    onPrimaryContainer = Color(0xFF002462),
    secondary = UnivoDeepPurple,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFECE4FF),
    onSecondaryContainer = Color(0xFF270A73),
    tertiary = UnivoCyanDark,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD1F4FF),
    onTertiaryContainer = Color(0xFF003544),
    background = UnivoPorcelain,
    onBackground = UnivoLightTextPrimary,
    surface = UnivoWhite,
    onSurface = UnivoLightTextPrimary,
    surfaceVariant = UnivoLightElevated,
    onSurfaceVariant = UnivoLightTextSecondary,
    surfaceContainerLowest = UnivoWhite,
    surfaceContainerLow = Color(0xFFF8FAFF),
    surfaceContainer = UnivoLightElevated,
    surfaceContainerHigh = UnivoLightHigh,
    surfaceContainerHighest = Color(0xFFD6E0F2),
    outline = UnivoLightOutline,
    outlineVariant = Color(0xFFE3EAF6),
    error = UnivoError,
    onError = Color.White,
    errorContainer = UnivoErrorContainerLight,
    onErrorContainer = Color(0xFF7F1D1D),
  )

private val DarkExtendedColors =
  UnivoExtendedColors(
    isDark = true,
    glassSurface = UnivoGlassDark,
    glassSurfaceStrong = UnivoGlassDarkStrong,
    glassBorder = UnivoGlassBorderDark,
    glowBlue = Color(0x550A84FF),
    glowPurple = Color(0x4D7038FF),
    glowCyan = Color(0x4000D4FF),
    success = UnivoSuccess,
    successContainer = UnivoSuccessContainerDark,
    warning = UnivoWarning,
    warningContainer = UnivoWarningContainerDark,
    infoContainer = Color(0xFF0D2142),
    brandGradient =
      Brush.linearGradient(colors = listOf(UnivoElectricBlue, UnivoDeepPurple, UnivoCyan)),
    accentGradient = Brush.linearGradient(colors = listOf(UnivoCyan, UnivoElectricBlue)),
    subtleSurfaceGradient =
      Brush.verticalGradient(colors = listOf(Color(0xFF101930), Color(0xFF070C18))),
    navBarBackground = Color(0xE6080D18),
    hairlineDivider = Color(0x296E9FFF),
  )

private val LightExtendedColors =
  UnivoExtendedColors(
    isDark = false,
    glassSurface = UnivoGlassLight,
    glassSurfaceStrong = UnivoGlassLightStrong,
    glassBorder = UnivoGlassBorderLight,
    glowBlue = Color(0x280A84FF),
    glowPurple = Color(0x227038FF),
    glowCyan = Color(0x2400D4FF),
    success = Color(0xFF059669),
    successContainer = UnivoSuccessContainerLight,
    warning = Color(0xFFD97706),
    warningContainer = UnivoWarningContainerLight,
    infoContainer = Color(0xFFE6F1FF),
    brandGradient =
      Brush.linearGradient(colors = listOf(UnivoElectricBlueDeep, UnivoDeepPurple, UnivoCyanDark)),
    accentGradient = Brush.linearGradient(colors = listOf(UnivoElectricBlue, UnivoCyanDark)),
    subtleSurfaceGradient =
      Brush.verticalGradient(colors = listOf(Color(0xFFFFFFFF), Color(0xFFF0F5FF))),
    navBarBackground = Color(0xEDFFFFFF),
    hairlineDivider = Color(0x220A84FF),
  )

val LocalUnivoExtendedColors = staticCompositionLocalOf { DarkExtendedColors }

object UnivoTheme {
  val extendedColors: UnivoExtendedColors
    @Composable get() = LocalUnivoExtendedColors.current
}

@Composable
fun UnivoTheme(
  themeMode: ThemeMode = ThemeMode.SYSTEM,
  content: @Composable () -> Unit,
) {
  val darkTheme =
    when (themeMode) {
      ThemeMode.SYSTEM -> isSystemInDarkTheme()
      ThemeMode.LIGHT -> false
      ThemeMode.DARK -> true
    }

  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
  val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

  val view = LocalView.current
  if (!view.isInEditMode) {
    SideEffect {
      val window = (view.context as? Activity)?.window ?: return@SideEffect
      val controller = WindowCompat.getInsetsController(window, view)
      controller.isAppearanceLightStatusBars = !darkTheme
      controller.isAppearanceLightNavigationBars = !darkTheme
    }
  }

  CompositionLocalProvider(LocalUnivoExtendedColors provides extendedColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = UnivoTypography,
      shapes = UnivoShapes,
      content = content,
    )
  }
}
