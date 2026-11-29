package com.ganggym.bamagang.workout.ui

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import ganggym.app.shared.generated.resources.Res
import ganggym.app.shared.generated.resources.inter_medium
import ganggym.app.shared.generated.resources.inter_regular
import ganggym.app.shared.generated.resources.inter_semibold
import ganggym.app.shared.generated.resources.oswald_bold
import ganggym.app.shared.generated.resources.oswald_medium
import ganggym.app.shared.generated.resources.oswald_semibold
import org.jetbrains.compose.resources.Font

// Ті самі стилі, що в Figma (Text styles): Oswald — заголовки, Inter — решта.
// Font(Res.font...) у Compose Multiplatform — @Composable, тому і Typography будується в composable.

@Composable
internal fun gangGymTypography(): Typography {
    val oswald = FontFamily(
        Font(Res.font.oswald_medium, FontWeight.Medium),
        Font(Res.font.oswald_semibold, FontWeight.SemiBold),
        Font(Res.font.oswald_bold, FontWeight.Bold),
    )
    val inter = FontFamily(
        Font(Res.font.inter_regular, FontWeight.Normal),
        Font(Res.font.inter_medium, FontWeight.Medium),
        Font(Res.font.inter_semibold, FontWeight.SemiBold),
    )

    fun style(family: FontFamily, weight: FontWeight, size: Int, lineHeight: Int, spacing: TextUnit = 0.sp) =
        TextStyle(
            fontFamily = family,
            fontWeight = weight,
            fontSize = size.sp,
            lineHeight = lineHeight.sp,
            letterSpacing = spacing,
        )

    return Typography(
        displayLarge = style(oswald, FontWeight.Bold, 57, 64),
        displayMedium = style(oswald, FontWeight.Bold, 45, 52),
        displaySmall = style(oswald, FontWeight.Bold, 36, 44),
        headlineLarge = style(oswald, FontWeight.SemiBold, 32, 40),
        headlineMedium = style(oswald, FontWeight.SemiBold, 28, 36),
        headlineSmall = style(oswald, FontWeight.SemiBold, 24, 32),
        titleLarge = style(oswald, FontWeight.Medium, 22, 28),
        titleMedium = style(inter, FontWeight.SemiBold, 16, 24, 0.15.sp),
        titleSmall = style(inter, FontWeight.SemiBold, 14, 20, 0.1.sp),
        bodyLarge = style(inter, FontWeight.Normal, 16, 24, 0.5.sp),
        bodyMedium = style(inter, FontWeight.Normal, 14, 20, 0.25.sp),
        bodySmall = style(inter, FontWeight.Normal, 12, 16, 0.4.sp),
        labelLarge = style(inter, FontWeight.Medium, 14, 20, 0.1.sp),
        labelMedium = style(inter, FontWeight.Medium, 12, 16, 0.5.sp),
        labelSmall = style(inter, FontWeight.Medium, 11, 16, 0.5.sp),
    )
}
