package com.framey.framey.ui.designsystem.theme

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

/**
 * 그림자 토큰. iOS DesignSystem `FrameyShadow`와 같은 값(x, y, blur, 색).
 * - iOS는 SwiftUI 특성상 radius = blur / 2로 근사하지만(iOS 주석: 피그마와 정확히 같지 않음),
 *   Compose dropShadow의 radius는 블러 반경이라 피그마 blur 값을 그대로 쓴다. 디자인 시안과 비교해 볼 것.
 */
enum class FrameyShadow(val x: Int, val y: Int, val blur: Int, val color: Color) {
    /** x: 0, y: 0, blur: 4, #007EFF 8% */
    Md(x = 0, y = 0, blur = 4, color = Color(0xFF007EFF).copy(alpha = 0.08f)),

    /** x: -4, y: 0, blur: 20, #000000 8% */
    Md2(x = -4, y = 0, blur = 20, color = Color.Black.copy(alpha = 0.08f)),

    /** x: 0, y: 3, blur: 15, #000000 10% */
    Md3(x = 0, y = 3, blur = 15, color = Color.Black.copy(alpha = 0.1f)),

    /** x: 0, y: 4, blur: 20, #000000 8% */
    Md4(x = 0, y = 4, blur = 20, color = Color.Black.copy(alpha = 0.08f)),
}

/** iOS `.shadow(.md3)`에 해당. 그림자는 모양(shape)을 따라 그려지므로, 둥근 요소는 같은 shape를 넘긴다. */
fun Modifier.frameyShadow(token: FrameyShadow, shape: Shape = RectangleShape): Modifier =
    dropShadow(
        shape = shape,
        shadow = Shadow(
            radius = token.blur.dp,
            color = token.color,
            offset = DpOffset(token.x.dp, token.y.dp),
        ),
    )
