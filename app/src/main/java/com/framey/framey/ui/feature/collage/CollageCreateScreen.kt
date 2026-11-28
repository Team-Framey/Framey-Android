package com.framey.framey.ui.feature.collage

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.framey.framey.ui.designsystem.theme.FrameyTheme

/** 콜라주 만들기 화면 (자리만 잡아 둔 상태). iOS CollageCreateFeature 자리. */
@Composable
fun CollageCreateScreen(contentPadding: PaddingValues = PaddingValues()) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentAlignment = Alignment.Center,
    ) {
        Text("콜라주 만들기")
    }
}

@Preview(showBackground = true)
@Composable
private fun CollageCreateScreenPreview() {
    FrameyTheme {
        CollageCreateScreen()
    }
}
