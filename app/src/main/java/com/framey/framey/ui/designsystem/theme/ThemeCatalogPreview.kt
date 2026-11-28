package com.framey.framey.ui.designsystem.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/** 디자인 토큰을 눈으로 확인하는 카탈로그. 앱에서는 쓰지 않는다(Preview 전용). */

@Preview(name = "색상", showBackground = true, widthDp = 360)
@Composable
private fun ColorCatalogPreview() {
    val colors = listOf(
        "White" to FrameyColor.White, "Black" to FrameyColor.Black,
        "Black10" to FrameyColor.Black10, "Black40" to FrameyColor.Black40, "Black70" to FrameyColor.Black70,
        "Gray50" to FrameyColor.Gray50, "Gray100" to FrameyColor.Gray100, "Gray200" to FrameyColor.Gray200,
        "Gray300" to FrameyColor.Gray300, "Gray400" to FrameyColor.Gray400, "Gray500" to FrameyColor.Gray500,
        "Gray600" to FrameyColor.Gray600, "Gray700" to FrameyColor.Gray700, "Gray800" to FrameyColor.Gray800,
        "Gray900" to FrameyColor.Gray900,
        "Primary100" to FrameyColor.Primary100, "Primary200" to FrameyColor.Primary200,
        "Primary300" to FrameyColor.Primary300, "Primary400" to FrameyColor.Primary400,
        "Primary500" to FrameyColor.Primary500, "Primary600" to FrameyColor.Primary600,
        "Primary700" to FrameyColor.Primary700, "Primary800" to FrameyColor.Primary800,
        "Primary900" to FrameyColor.Primary900,
        "Yellow01" to FrameyColor.Yellow01, "Yellow02" to FrameyColor.Yellow02, "KakaoBg" to FrameyColor.KakaoBg,
    )
    FrameyTheme {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            colors.forEach { (name, color) -> ColorRow(name, color) }
        }
    }
}

@Composable
private fun ColorRow(name: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(Modifier.size(28.dp).background(FrameyColor.Gray200).padding(1.dp).background(color))
        Text(name, style = FrameyTypography.BodyM14)
    }
}

@Preview(name = "글자 스타일", showBackground = true, widthDp = 360)
@Composable
private fun TypographyCatalogPreview() {
    val styles = listOf(
        "DisplaySB36" to FrameyTypography.DisplaySB36, "DisplaySB32" to FrameyTypography.DisplaySB32,
        "DisplaySB28" to FrameyTypography.DisplaySB28,
        "TitleSB24" to FrameyTypography.TitleSB24, "TitleM24" to FrameyTypography.TitleM24,
        "TitleSB20" to FrameyTypography.TitleSB20, "TitleM20" to FrameyTypography.TitleM20,
        "TitleSB18" to FrameyTypography.TitleSB18, "TitleM18" to FrameyTypography.TitleM18,
        "BodySB16" to FrameyTypography.BodySB16, "BodyM16" to FrameyTypography.BodyM16,
        "BodyM16Tight" to FrameyTypography.BodyM16Tight, "BodyR16" to FrameyTypography.BodyR16,
        "BodySB14" to FrameyTypography.BodySB14, "BodyM14" to FrameyTypography.BodyM14,
        "BodyR14" to FrameyTypography.BodyR14,
        "CaptionSB12" to FrameyTypography.CaptionSB12, "CaptionM12" to FrameyTypography.CaptionM12,
        "CaptionR12" to FrameyTypography.CaptionR12, "CaptionM10" to FrameyTypography.CaptionM10,
        "EnM32" to FrameyTypography.EnM32, "EnM24" to FrameyTypography.EnM24,
        "EnSB20" to FrameyTypography.EnSB20, "EnM20" to FrameyTypography.EnM20, "EnR20" to FrameyTypography.EnR20,
        "EnSB18" to FrameyTypography.EnSB18, "EnM18" to FrameyTypography.EnM18, "EnR18" to FrameyTypography.EnR18,
        "EnM16" to FrameyTypography.EnM16, "EnM16Tight" to FrameyTypography.EnM16Tight,
    )
    FrameyTheme {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            styles.forEach { (name, style) -> TypographyRow(name, style) }
        }
    }
}

@Preview(name = "반경·그림자", showBackground = true, widthDp = 360)
@Composable
private fun RadiusShadowCatalogPreview() {
    val radii = listOf(
        "Sm" to FrameyRadius.Sm, "Md" to FrameyRadius.Md, "Lg" to FrameyRadius.Lg, "Xl" to FrameyRadius.Xl,
        "Xl2" to FrameyRadius.Xl2, "Xl2_5" to FrameyRadius.Xl2_5, "Xl3" to FrameyRadius.Xl3, "Full" to FrameyRadius.Full,
    )
    FrameyTheme {
        Column(
            Modifier.background(FrameyColor.White).padding(FrameySpacing.S24),
            verticalArrangement = Arrangement.spacedBy(FrameySpacing.S24),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(FrameySpacing.S12)) {
                radii.take(4).forEach { (name, shape) -> RadiusSample(name, shape) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(FrameySpacing.S12)) {
                radii.drop(4).forEach { (name, shape) -> RadiusSample(name, shape) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(FrameySpacing.S24)) {
                FrameyShadow.entries.forEach { token ->
                    Box(
                        Modifier
                            .size(56.dp)
                            .frameyShadow(token, FrameyRadius.Xl)
                            .background(FrameyColor.White, FrameyRadius.Xl),
                        contentAlignment = Alignment.Center,
                    ) { Text(token.name, style = FrameyTypography.CaptionM12) }
                }
            }
        }
    }
}

@Composable
private fun RadiusSample(name: String, shape: androidx.compose.ui.graphics.Shape) {
    Box(
        Modifier.size(width = 64.dp, height = 40.dp).background(FrameyColor.Primary200, shape),
        contentAlignment = Alignment.Center,
    ) { Text(name, style = FrameyTypography.CaptionM12) }
}

@Composable
private fun TypographyRow(name: String, style: TextStyle) {
    val sample = if (name.startsWith("En")) "Framey Collage" else "프레이미 콜라주"
    Text("$name  $sample", style = style)
}
