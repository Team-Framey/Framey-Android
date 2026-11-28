package com.framey.framey.ui.feature.main

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.framey.framey.ui.designsystem.theme.FrameyTheme
import com.framey.framey.ui.feature.home.HomeScreen
import com.framey.framey.ui.feature.library.LibraryScreen
import com.framey.framey.ui.feature.profile.ProfileScreen

/**
 * 하단 탭 3개(홈·보관함·프로필)를 담는 화면. iOS MainTabFeature 자리.
 * 선택된 탭은 이 화면이 갖고(State Hoisting), 탭바는 값과 콜백만 받는다.
 */
@Composable
fun MainTabScreen(onCreateCollageClick: () -> Unit) {
    var selectedTab by rememberSaveable { mutableStateOf(MainTab.Home) }

    Scaffold(
        bottomBar = {
            MainBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { tab -> selectedTab = tab }
            )
        }
    ) { innerPadding ->
        when (selectedTab) {
            MainTab.Home -> HomeScreen(
                onCreateCollageClick = onCreateCollageClick,
                contentPadding = innerPadding
            )

            MainTab.Library -> LibraryScreen(innerPadding)
            MainTab.Profile -> ProfileScreen(innerPadding)
        }
    }
}

private enum class MainTab(val label: String, val icon: String) {
    Home("홈", "\uD83C\uDFE0"),
    Library("보관함", "\uD83D\uDDBC\uFE0F"),
    Profile("프로필", "\uD83D\uDC64")
}

@Composable
private fun MainBottomBar(
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
) {
    NavigationBar {
        MainTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = selectedTab == tab,
                onClick = { onTabSelected(tab) },
                icon = { Text(tab.icon) },
                label = { Text(tab.label) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainTabScreenPreview() {
    FrameyTheme {
        MainTabScreen(onCreateCollageClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun MainBottomBarPreview() {
    FrameyTheme {
        MainBottomBar(selectedTab = MainTab.Library, onTabSelected = {})
    }
}
