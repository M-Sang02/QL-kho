package com.kho.glass.ui

import android.app.Activity
import android.graphics.drawable.ColorDrawable
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

enum class ThemeMode(val title: String) {
    SYSTEM("Theo hệ thống"),
    LIGHT("Sáng"),
    DARK("Tối"),
    CUSTOM("Tùy chỉnh")
}

data class AppAppearance(
    val mode: ThemeMode = ThemeMode.SYSTEM,
    val backgroundHex: String = "#F7FBFF",
    val buttonHex: String = "#0EA5E9",
    val secondaryHex: String = "#E0F2FE",
    val textHex: String = "#0B0F14",
    val customTextEnabled: Boolean = false,
    val bottomTabHeightDp: Float = 64f,
    val bottomTabSpacingDp: Float = 10f,
    val glassEffectEnabled: Boolean = false,
    val glassBlurDp: Float = 18f,
    val glassBackgroundAlpha: Float = 0.32f
)

@Composable
fun KhoTheme(
    appearance: AppAppearance,
    content: @Composable () -> Unit
) {
    val dark = when (appearance.mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.CUSTOM -> false
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val accent = colorFromHex(appearance.buttonHex) ?: Color(0xFF0EA5E9)
    // Dark mode derives its secondary from the accent instead of reusing the
    // light blue value, so surfaces stay in one slate-blue family.
    val secondaryAccent = if (dark) {
        accent.copy(alpha = 0.32f).compositeOver(Color(0xFF0E1B22))
    } else {
        when {
            appearance.secondaryHex.equals("#E0F2FE", ignoreCase = true) ||
                appearance.secondaryHex.equals("#E8F2FA", ignoreCase = true) ||
                appearance.secondaryHex.equals("#E8E1F2", ignoreCase = true) ->
                Color(0xFFE0F2FE)
            else -> colorFromHex(appearance.secondaryHex) ?: Color(0xFFE0F2FE)
        }
    }
    val customBackground = if (appearance.mode == ThemeMode.CUSTOM) {
        colorFromHex(appearance.backgroundHex)
    } else {
        null
    }
    val systemBackground = if (dark) Color(0xFF0A161C) else Color(0xFFF7FBFF)
    val background = customBackground?.compositeOver(systemBackground) ?: systemBackground
    val textColor = when {
        appearance.customTextEnabled -> colorFromHex(appearance.textHex)
            ?: if (dark) Color.White else contrastingText(background)
        dark -> Color.White
        else -> contrastingText(background)
    }
    val base = if (dark) {
        darkColorScheme(
            primary = accent,
            onPrimary = if (appearance.customTextEnabled) textColor else contrastingText(accent),
            primaryContainer = Color(0xFF0F3C55),
            onPrimaryContainer = Color(0xFFCDE9FF),
            secondary = secondaryAccent,
            onSecondary = contrastingText(secondaryAccent),
            secondaryContainer = secondaryAccent,
            onSecondaryContainer = if (appearance.customTextEnabled) {
                textColor
            } else {
                contrastingText(secondaryAccent)
            },
            tertiary = Color(0xFF9FCBEA),
            onTertiary = Color(0xFF00344A),
            tertiaryContainer = Color(0xFF173B4F),
            onTertiaryContainer = Color(0xFFCDE9FF),
            background = Color(0xFF0A161C),
            onBackground = Color.White,
            surface = Color(0xFF0E1B22),
            onSurface = Color.White,
            surfaceVariant = secondaryAccent,
            onSurfaceVariant = Color(0xFFC9D4DF),
            surfaceTint = accent,
            inverseSurface = Color(0xFFE3EAF1),
            inverseOnSurface = Color(0xFF26313B),
            inversePrimary = Color(0xFF005B84),
            outline = Color(0xFF8B99A6),
            outlineVariant = Color(0xFF3A4754),
            surfaceDim = Color(0xFF0A161C),
            surfaceBright = Color(0xFF2B3947),
            surfaceContainerLowest = Color(0xFF081217),
            surfaceContainerLow = Color(0xFF0E1B22),
            surfaceContainer = Color(0xFF132129),
            surfaceContainerHigh = Color(0xFF182831),
            surfaceContainerHighest = Color(0xFF1C2E38),
            scrim = Color.Black
        )
    } else {
        lightColorScheme(
            primary = accent,
            onPrimary = if (appearance.customTextEnabled) textColor else contrastingText(accent),
            primaryContainer = Color(0xFFD8EEFF),
            onPrimaryContainer = Color(0xFF00344F),
            secondary = secondaryAccent,
            onSecondary = contrastingText(secondaryAccent),
            secondaryContainer = secondaryAccent,
            onSecondaryContainer = if (appearance.customTextEnabled) {
                textColor
            } else {
                contrastingText(secondaryAccent)
            },
            tertiary = Color(0xFF4C6A80),
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFD3E5F3),
            onTertiaryContainer = Color(0xFF0C2F43),
            background = Color(0xFFF7FBFF),
            onBackground = Color(0xFF0B0F14),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF0B0F14),
            surfaceVariant = secondaryAccent,
            onSurfaceVariant = Color(0xFF1F2A33),
            surfaceTint = accent,
            inverseSurface = Color(0xFF1B2733),
            inverseOnSurface = Color(0xFFEAF1F8),
            inversePrimary = Color(0xFF7CCBFF),
            outline = Color(0xFF6B7B8A),
            outlineVariant = Color(0xFFC9D6E2),
            surfaceDim = Color(0xFFD6E2EC),
            surfaceBright = Color(0xFFFFFFFF),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF7FAFD),
            surfaceContainer = Color(0xFFF2F7FB),
            surfaceContainerHigh = Color(0xFFEDF3F9),
            surfaceContainerHighest = Color(0xFFE8EFF6),
            scrim = Color.Black
        )
    }
    val scheme = base.copy(
        primary = accent,
        secondary = secondaryAccent,
        secondaryContainer = secondaryAccent,
        onSurface = textColor,
        onSurfaceVariant = textColor,
        onBackground = textColor,
        tertiary = textColor,
        surfaceVariant = secondaryAccent,
        surfaceTint = accent,
        surface = customBackground ?: base.surface,
        background = background
    )
    val pageTop = scheme.background
    val pageMid = scheme.primary.copy(alpha = if (dark) 0.08f else 0.04f).compositeOver(pageTop)
    val pageBottom = scheme.primary.copy(alpha = if (dark) 0.16f else 0.12f).compositeOver(pageTop)
    // Keep the window behind the transparent status/navigation bars in the
    // page color so the system bar never turns into a hard white strip, and
    // flip the icon tint with the theme so it stays readable.
    val view = LocalView.current
    val backgroundArgb = background.toArgb()
    SideEffect {
        val window = (view.context as? Activity)?.window ?: return@SideEffect
        window.setBackgroundDrawable(ColorDrawable(backgroundArgb))
        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = !dark
            isAppearanceLightNavigationBars = !dark
        }
    }
    MaterialTheme(colorScheme = scheme) {
        CompositionLocalProvider(LocalContentColor provides scheme.onBackground) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.linearGradient(listOf(pageTop, pageMid, pageBottom)))
            ) {
                content()
            }
        }
    }
}

private fun contrastingText(background: Color): Color {
    fun linear(channel: Float): Double {
        val value = channel.toDouble()
        return if (value <= 0.04045) value / 12.92 else Math.pow((value + 0.055) / 1.055, 2.4)
    }

    val luminance = 0.2126 * linear(background.red) +
        0.7152 * linear(background.green) +
        0.0722 * linear(background.blue)
    return if (luminance > 0.179) Color.Black else Color.White
}

fun colorFromHex(value: String): Color? =
    try {
        Color(android.graphics.Color.parseColor(value.trim()))
    } catch (_: IllegalArgumentException) {
        null
    }

fun normalizeHex(value: String): String? {
    val normalized = value.trim().let { if (it.startsWith("#")) it else "#$it" }
    return if (colorFromHex(normalized) != null && normalized.length in setOf(7, 9)) {
        normalized.uppercase()
    } else {
        null
    }
}
