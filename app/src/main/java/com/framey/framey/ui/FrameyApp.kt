package com.framey.framey.ui

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.framey.framey.ui.feature.collage.CollageCreateScreen
import com.framey.framey.ui.feature.main.MainTabScreen
import com.framey.framey.ui.navigation.CollageCreateRoute
import com.framey.framey.ui.navigation.MainRoute

/**
 * 앱의 루트 화면. iOS AppFeature 자리.
 * backStack은 탭 화면 하나로 시작하고, 콜라주 화면은 그 위로 push한다(탭바를 가림).
 */
@Composable
fun FrameyApp() {
    val backStack = rememberNavBackStack(MainRoute)

    NavDisplay(backStack = backStack, entryProvider = entryProvider {
        entry<MainRoute> {
            MainTabScreen(
                onCreateCollageClick = { backStack.add(CollageCreateRoute) }
            )
        }
        entry<CollageCreateRoute> {
            CollageCreateScreen()
        }
    })
}
