package com.framey.framey.ui.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.framey.framey.R

val Pretendard = FontFamily(
    Font(R.font.pretendard_regular, FontWeight.Normal),
    Font(R.font.pretendard_medium, FontWeight.Medium),
    Font(R.font.pretendard_semibold, FontWeight.SemiBold),
)

val Poppins = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_semibold, FontWeight.SemiBold),
)

/**
 * Framey 글자 스타일. iOS DesignSystem `Typography`(+English)와 같은 이름·값.
 * - 자간은 iOS처럼 글자 크기의 퍼센트(기본 -1%)
 * - 줄 높이는 iOS도 아직 미정(TODO)이라 폰트 기본값을 쓴다
 */
object FrameyTypography {

    // Display
    val DisplaySB36 = pretendard(FontWeight.SemiBold, 36)
    val DisplaySB32 = pretendard(FontWeight.SemiBold, 32)
    val DisplaySB28 = pretendard(FontWeight.SemiBold, 28)

    // Title
    val TitleSB24 = pretendard(FontWeight.SemiBold, 24)
    val TitleM24 = pretendard(FontWeight.Medium, 24)
    val TitleSB20 = pretendard(FontWeight.SemiBold, 20)
    val TitleM20 = pretendard(FontWeight.Medium, 20)
    val TitleSB18 = pretendard(FontWeight.SemiBold, 18)
    val TitleM18 = pretendard(FontWeight.Medium, 18)

    // Body
    val BodySB16 = pretendard(FontWeight.SemiBold, 16)
    val BodyM16 = pretendard(FontWeight.Medium, 16)
    val BodyM16Tight = pretendard(FontWeight.Medium, 16, letterSpacingPercent = -4f)
    val BodyR16 = pretendard(FontWeight.Normal, 16)
    val BodySB14 = pretendard(FontWeight.SemiBold, 14)
    val BodyM14 = pretendard(FontWeight.Medium, 14)
    val BodyR14 = pretendard(FontWeight.Normal, 14)

    // Caption
    val CaptionSB12 = pretendard(FontWeight.SemiBold, 12)
    val CaptionM12 = pretendard(FontWeight.Medium, 12)
    val CaptionR12 = pretendard(FontWeight.Normal, 12)
    val CaptionM10 = pretendard(FontWeight.Medium, 10)

    // English (Poppins)
    val EnM32 = poppins(FontWeight.Medium, 32, letterSpacingPercent = 0f)
    val EnM24 = poppins(FontWeight.Medium, 24, letterSpacingPercent = 0f)
    val EnSB20 = poppins(FontWeight.SemiBold, 20)
    val EnM20 = poppins(FontWeight.Medium, 20)
    val EnR20 = poppins(FontWeight.Normal, 20)
    val EnSB18 = poppins(FontWeight.SemiBold, 18)
    val EnM18 = poppins(FontWeight.Medium, 18)
    val EnR18 = poppins(FontWeight.Normal, 18)
    val EnM16 = poppins(FontWeight.Medium, 16)
    val EnM16Tight = poppins(FontWeight.Medium, 16, letterSpacingPercent = -3f)
}

private const val DEFAULT_LETTER_SPACING_PERCENT = -1f

private fun pretendard(
    weight: FontWeight,
    size: Int,
    letterSpacingPercent: Float = DEFAULT_LETTER_SPACING_PERCENT,
) = TextStyle(
    fontFamily = Pretendard,
    fontWeight = weight,
    fontSize = size.sp,
    letterSpacing = (letterSpacingPercent / 100).em,
)

private fun poppins(
    weight: FontWeight,
    size: Int,
    letterSpacingPercent: Float = DEFAULT_LETTER_SPACING_PERCENT,
) = pretendard(weight, size, letterSpacingPercent).copy(fontFamily = Poppins)

/**
 * Material 컴포넌트가 쓰는 기본 글자 스타일. 크기는 Material 기본값 그대로 두고 글꼴만 Pretendard로 바꾼다.
 * (지정하지 않은 Text도 Pretendard로 나오게 하는 안전망. 화면에서는 FrameyTypography를 직접 쓴다)
 */
private val MaterialDefault = Typography()

val Typography = Typography(
    displayLarge = MaterialDefault.displayLarge.copy(fontFamily = Pretendard),
    displayMedium = MaterialDefault.displayMedium.copy(fontFamily = Pretendard),
    displaySmall = MaterialDefault.displaySmall.copy(fontFamily = Pretendard),
    headlineLarge = MaterialDefault.headlineLarge.copy(fontFamily = Pretendard),
    headlineMedium = MaterialDefault.headlineMedium.copy(fontFamily = Pretendard),
    headlineSmall = MaterialDefault.headlineSmall.copy(fontFamily = Pretendard),
    titleLarge = MaterialDefault.titleLarge.copy(fontFamily = Pretendard),
    titleMedium = MaterialDefault.titleMedium.copy(fontFamily = Pretendard),
    titleSmall = MaterialDefault.titleSmall.copy(fontFamily = Pretendard),
    bodyLarge = MaterialDefault.bodyLarge.copy(fontFamily = Pretendard),
    bodyMedium = MaterialDefault.bodyMedium.copy(fontFamily = Pretendard),
    bodySmall = MaterialDefault.bodySmall.copy(fontFamily = Pretendard),
    labelLarge = MaterialDefault.labelLarge.copy(fontFamily = Pretendard),
    labelMedium = MaterialDefault.labelMedium.copy(fontFamily = Pretendard),
    labelSmall = MaterialDefault.labelSmall.copy(fontFamily = Pretendard),
)
