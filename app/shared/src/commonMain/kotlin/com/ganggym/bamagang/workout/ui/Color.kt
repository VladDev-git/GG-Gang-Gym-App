package com.ganggym.bamagang.workout.ui

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Палітра — ті самі кольори, що в Figma (колекція Primitives).
// Напряму в UI не використовувати: тільки через MaterialTheme.colorScheme.

private val Concrete950 = Color(0xFF0E0E0E)
private val Concrete900 = Color(0xFF161616)
private val Concrete850 = Color(0xFF1E1E1E)
private val Concrete800 = Color(0xFF272727)
private val Concrete700 = Color(0xFF343434)
private val Concrete600 = Color(0xFF4D4D4B)
private val Concrete500 = Color(0xFF6E6D6A)
private val Concrete300 = Color(0xFFB5B3AE)
private val Concrete200 = Color(0xFFD5D2CC)
private val Concrete100 = Color(0xFFE8E6E1)
private val Concrete50 = Color(0xFFF4F2EE)
private val White = Color(0xFFFFFFFF)

private val Brick900 = Color(0xFF3D1505)
private val Brick800 = Color(0xFF5C210A)
private val Brick600 = Color(0xFFC94E1B)
private val Brick500 = Color(0xFFE8622C)
private val Brick400 = Color(0xFFF07D4D)
private val Brick100 = Color(0xFFFCE3D6)

private val Red900 = Color(0xFF410E0B)
private val Red800 = Color(0xFF6E1A15)
private val Red600 = Color(0xFFB3261E)
private val Red300 = Color(0xFFF2B8B5)
private val Red100 = Color(0xFFF9DEDC)

// Ролі — як у Figma (колекції Color Dark / Color Light).
// tertiary, inverse* і surfaceContainer{Lowest,Low,Highest} у Figma немає:
// задані тут, щоб у компоненти не просочувались стандартні фіолетові кольори M3.

internal val DarkColors = darkColorScheme(
    primary = Brick500,
    onPrimary = Concrete950,
    primaryContainer = Brick800,
    onPrimaryContainer = Brick100,
    inversePrimary = Brick600,
    secondary = Concrete200,
    onSecondary = Concrete950,
    secondaryContainer = Concrete700,
    onSecondaryContainer = Concrete100,
    tertiary = Concrete200,
    onTertiary = Concrete950,
    tertiaryContainer = Concrete700,
    onTertiaryContainer = Concrete100,
    background = Concrete900,
    onBackground = Concrete100,
    surface = Concrete900,
    onSurface = Concrete100,
    surfaceVariant = Concrete800,
    onSurfaceVariant = Concrete300,
    surfaceTint = Brick500,
    inverseSurface = Concrete100,
    inverseOnSurface = Concrete900,
    error = Red300,
    onError = Red900,
    errorContainer = Red800,
    onErrorContainer = Red100,
    outline = Concrete600,
    outlineVariant = Concrete700,
    surfaceDim = Concrete950,
    surfaceBright = Concrete800,
    surfaceContainerLowest = Concrete950,
    surfaceContainerLow = Concrete900,
    surfaceContainer = Concrete850,
    surfaceContainerHigh = Concrete800,
    surfaceContainerHighest = Concrete700,
)

internal val LightColors = lightColorScheme(
    primary = Brick600,
    onPrimary = Concrete50,
    primaryContainer = Brick100,
    onPrimaryContainer = Brick900,
    inversePrimary = Brick400,
    secondary = Concrete800,
    onSecondary = Concrete50,
    secondaryContainer = Concrete200,
    onSecondaryContainer = Concrete900,
    tertiary = Concrete800,
    onTertiary = Concrete50,
    tertiaryContainer = Concrete200,
    onTertiaryContainer = Concrete900,
    background = Concrete50,
    onBackground = Concrete950,
    surface = Concrete50,
    onSurface = Concrete950,
    surfaceVariant = Concrete200,
    onSurfaceVariant = Concrete600,
    surfaceTint = Brick600,
    inverseSurface = Concrete800,
    inverseOnSurface = Concrete100,
    error = Red600,
    onError = White,
    errorContainer = Red100,
    onErrorContainer = Red900,
    outline = Concrete500,
    outlineVariant = Concrete300,
    surfaceDim = Concrete200,
    surfaceBright = Concrete50,
    surfaceContainerLowest = White,
    surfaceContainerLow = Concrete50,
    surfaceContainer = Concrete100,
    surfaceContainerHigh = Concrete200,
    surfaceContainerHighest = Concrete200,
)
