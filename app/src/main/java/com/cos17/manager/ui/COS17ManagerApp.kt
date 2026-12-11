package com.cos17.manager.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** ColorOS 17 品牌主色：系统蓝 */
val CosBlue = Color(0xFF0080FF)
/** ColorOS 17 成功色：系统绿 */
val CosSuccess = Color(0xFF00BD13)
/** ColorOS 17 警告色 */
val CosWarning = Color(0xFFFF8A00)
/** ColorOS 17 错误色 */
val CosError = Color(0xFFE64545)

// ---------- 浅色（ColorOS 17 默认） ----------
private val CosLightBackground = Color(0xFFF0F1F2)
private val CosLightSurface = Color(0xFFFFFFFF)
private val CosLightSurfaceVariant = Color(0xFFF6F7F8)
private val CosLightTextPrimary = Color(0xFF1A1A1A)
private val CosLightTextSecondary = Color(0xFF999999)
private val CosLightTextTertiary = Color(0xFFBBBBBB)
private val CosLightDivider = Color(0xFFEBEBEB)
private val CosLightBlueContainer = Color(0xFFE8F1FF)

// ---------- 深色（ColorOS 17 暗色） ----------
private val CosDarkBackground = Color(0xFF101010)
private val CosDarkSurface = Color(0xFF1E1E1E)
private val CosDarkSurfaceVariant = Color(0xFF262628)
private val CosDarkTextPrimary = Color(0xFFF2F2F2)
private val CosDarkTextSecondary = Color(0xFF8A8A8A)
private val CosDarkTextTertiary = Color(0xFF5C5C5C)
private val CosDarkDivider = Color(0xFF2C2C2E)
private val CosDarkBlueContainer = Color(0xFF10243D)

private val LightColors = lightColorScheme(
    primary = CosBlue,
    onPrimary = Color.White,
    primaryContainer = CosLightBlueContainer,
    onPrimaryContainer = CosBlue,
    secondary = CosSuccess,
    onSecondary = Color.White,
    background = CosLightBackground,
    onBackground = CosLightTextPrimary,
    surface = CosLightSurface,
    onSurface = CosLightTextPrimary,
    surfaceVariant = CosLightSurfaceVariant,
    onSurfaceVariant = CosLightTextSecondary,
    outline = CosLightDivider,
    error = CosError,
    onError = Color.White
)

private val DarkColors = darkColorScheme(
    primary = CosBlue,
    onPrimary = Color.White,
    primaryContainer = CosDarkBlueContainer,
    onPrimaryContainer = CosBlue,
    secondary = CosSuccess,
    onSecondary = Color.White,
    background = CosDarkBackground,
    onBackground = CosDarkTextPrimary,
    surface = CosDarkSurface,
    onSurface = CosDarkTextPrimary,
    surfaceVariant = CosDarkSurfaceVariant,
    onSurfaceVariant = CosDarkTextSecondary,
    outline = CosDarkDivider,
    error = CosError,
    onError = Color.White
)

/**
 * ColorOS 17 风格调色板，供界面直接取用。
 * 通过 [isDark] 区分明暗，避免各处硬编码颜色。
 */
data class Cos17Palette(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val divider: Color,
    val blueContainer: Color,
    val accent: Color
)

val LocalCos17Palette = androidx.compose.runtime.staticCompositionLocalOf {
    Cos17Palette(
        background = CosLightBackground,
        surface = CosLightSurface,
        surfaceVariant = CosLightSurfaceVariant,
        textPrimary = CosLightTextPrimary,
        textSecondary = CosLightTextSecondary,
        textTertiary = CosLightTextTertiary,
        divider = CosLightDivider,
        blueContainer = CosLightBlueContainer,
        accent = CosBlue
    )
}

fun cos17Palette(isDark: Boolean): Cos17Palette = if (isDark) {
    Cos17Palette(
        background = CosDarkBackground,
        surface = CosDarkSurface,
        surfaceVariant = CosDarkSurfaceVariant,
        textPrimary = CosDarkTextPrimary,
        textSecondary = CosDarkTextSecondary,
        textTertiary = CosDarkTextTertiary,
        divider = CosDarkDivider,
        blueContainer = CosDarkBlueContainer,
        accent = CosBlue
    )
} else {
    Cos17Palette(
        background = CosLightBackground,
        surface = CosLightSurface,
        surfaceVariant = CosLightSurfaceVariant,
        textPrimary = CosLightTextPrimary,
        textSecondary = CosLightTextSecondary,
        textTertiary = CosLightTextTertiary,
        divider = CosLightDivider,
        blueContainer = CosLightBlueContainer,
        accent = CosBlue
    )
}

/**
 * ColorOS 17 主题包装。
 */
@Composable
fun COS17ManagerApp(content: @Composable () -> Unit = {}) {
    val dark = isSystemInDarkTheme()
    androidx.compose.runtime.CompositionLocalProvider(
        LocalCos17Palette provides cos17Palette(dark)
    ) {
        MaterialTheme(
            colorScheme = if (dark) DarkColors else LightColors,
            content = { HomeScreen() }
        )
    }
}
