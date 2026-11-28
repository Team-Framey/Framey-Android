package com.framey.framey.ui.feature.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.framey.framey.R
import com.framey.framey.ui.designsystem.component.FrameyBottomNavigation
import com.framey.framey.ui.designsystem.component.FrameyBottomNavigationItem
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding(),
                contentAlignment = Alignment.Center
            ) {
                FrameyBottomNavigation(
                    items = MainTab.entries,
                    selectedItem = selectedTab,
                    onItemSelected = { tab -> selectedTab = tab }
                )
            }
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

private enum class MainTab(
    override val icon: Int,
    override val selectedIcon: Int,
    override val label: String
) : FrameyBottomNavigationItem {
    Home(R.drawable.ic_bottom_nav_home, R.drawable.ic_bottom_nav_home_selected, "홈"),
    Library(R.drawable.ic_bottom_nav_library, R.drawable.ic_bottom_nav_library_selected, "보관함"),
    Profile(R.drawable.ic_bottom_nav_profile, R.drawable.ic_bottom_nav_profile_selected, "프로필"),
}

@Preview(showBackground = true)
@Composable
private fun MainTabScreenPreview() {
    FrameyTheme {
        MainTabScreen(onCreateCollageClick = {})
    }
}

