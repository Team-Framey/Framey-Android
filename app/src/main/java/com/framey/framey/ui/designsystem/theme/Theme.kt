package com.framey.framey.ui.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

/**
 * Material 컴포넌트(Button, Scaffold 등)가 쓰는 기본 색을 Framey 색으로 연결한다.
 * - iOS처럼 항상 밝은 테마 (시스템 다크 모드를 따르지 않음)
 * - Android 12+ 배경화면 색 따라가기(dynamic color)는 쓰지 않음
 */
private val FrameyColorScheme = lightColorScheme(
    primary = FrameyColor.Primary500,
    onPrimary = FrameyColor.White,
    background = FrameyColor.White,
    onBackground = FrameyColor.Black,
    surface = FrameyColor.White,
    onSurface = FrameyColor.Black,
)

@Composable
fun FrameyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FrameyColorScheme,
        typography = Typography,
        content = content,
    )
}
