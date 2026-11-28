package com.framey.framey.ui.designsystem.theme

import androidx.compose.ui.graphics.Color

/**
 * Framey 색상 토큰. iOS DesignSystem `FrameyColor`와 같은 이름·값.
 * iOS처럼 고정값이며 다크 모드용 색은 없다.
 */
object FrameyColor {

    // Static
    val Clear = Color.Transparent
    val White = Color(0xFFFFFFFF)
    val Black = Color(0xFF090A0A)

    // Opacity (Black 기준)
    val Black10 = Black.copy(alpha = 0.1f)
    val Black40 = Black.copy(alpha = 0.4f)
    val Black70 = Black.copy(alpha = 0.7f)

    // Gray
    val Gray50 = Color(0xFFFCFCFD)
    val Gray100 = Color(0xFFF3F4F6)
    val Gray200 = Color(0xFFE6E7EB)
    val Gray300 = Color(0xFFD2D5DA)
    val Gray400 = Color(0xFF9DA1AC)
    val Gray500 = Color(0xFF747883)
    val Gray600 = Color(0xFF555964)
    val Gray700 = Color(0xFF373B46)
    val Gray800 = Color(0xFF272B36)
    val Gray900 = Color(0xFF181C25)

    // Primary
    val Primary100 = Color(0xFFE7F7FF)
    val Primary200 = Color(0xFFC2ECFF)
    val Primary300 = Color(0xFF89DCFF)
    val Primary400 = Color(0xFF4DCCFF)
    val Primary500 = Color(0xFF11B8FF)
    val Primary600 = Color(0xFF0095D6)
    val Primary700 = Color(0xFF0075AD)
    val Primary800 = Color(0xFF005984)
    val Primary900 = Color(0xFF003D5C)

    // Sub
    val Yellow01 = Color(0xFFFFF4BF)
    val Yellow02 = Color(0xFFFFE772)

    // ETC
    val KakaoBg = Color(0xFFFEE500)
}
