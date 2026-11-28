package com.framey.framey.ui.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

/**
 * 모서리 반경 토큰. iOS DesignSystem `FrameyRadius`와 같은 값.
 * iOS는 반경 값을 주고 `FrameyRoundedShape`로 감싸지만, Compose는 모양(Shape) 자체를 넘기므로 바로 Shape로 둔다.
 * 사용: Modifier.clip(FrameyRadius.Lg), Modifier.background(color, FrameyRadius.Full)
 */
object FrameyRadius {
    val Sm = RoundedCornerShape(4.dp)
    val Md = RoundedCornerShape(6.dp)
    val Lg = RoundedCornerShape(8.dp)
    val Xl = RoundedCornerShape(12.dp)
    val Xl2 = RoundedCornerShape(16.dp) // iOS `2xl`
    val Xl2_5 = RoundedCornerShape(20.dp) // iOS `2.5xl`
    val Xl3 = RoundedCornerShape(24.dp) // iOS `3xl`

    /** 짧은 변의 절반. 정사각형은 원, 직사각형은 캡슐 (iOS `full`). */
    val Full = RoundedCornerShape(percent = 50)
}
