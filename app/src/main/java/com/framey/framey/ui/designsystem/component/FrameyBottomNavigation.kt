package com.framey.framey.ui.designsystem.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.framey.framey.R
import com.framey.framey.ui.designsystem.theme.FrameyColor
import com.framey.framey.ui.designsystem.theme.FrameyRadius
import com.framey.framey.ui.designsystem.theme.FrameyTheme

interface FrameyBottomNavigationItem {
    @get:DrawableRes
    val icon: Int
    @get:DrawableRes
    val selectedIcon: Int
    val label: String
}

@Composable
fun <T : FrameyBottomNavigationItem> FrameyBottomNavigation(
    items: List<T>,
    selectedItem: T,
    onItemSelected: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .dropShadow(
                shape = FrameyRadius.Full,
                shadow = Shadow(
                    radius = 14.dp,
                    color = Color(0xFF131414).copy(alpha = 0.1f)
                )
            )
            .background(color = FrameyColor.White.copy(alpha = 0.8f), shape = FrameyRadius.Full)
            .padding(horizontal = 12.dp, vertical = 16.dp)
    ) {
        items.forEach { item ->
            FrameyBottomNavigationButton(
                icon = item.icon,
                selectedIcon = item.selectedIcon,
                contentDescription = item.label,
                isSelected = item == selectedItem,
                onClick = { onItemSelected(item) }
            )
        }
    }
}

@Composable
fun FrameyBottomNavigationButton(
    @DrawableRes icon: Int,
    @DrawableRes selectedIcon: Int,
    contentDescription: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(if (isSelected) selectedIcon else icon),
        contentDescription = contentDescription,
        modifier = modifier
            .clip(shape = FrameyRadius.Full)
            .background(color = if (isSelected) FrameyColor.Black10 else FrameyColor.Clear)
            .clickable(onClick = onClick)
            .padding(all = 8.dp)
            .size(size = 28.dp)
    )
}

private enum class PreviewTab(
    override val icon: Int,
    override val selectedIcon: Int,
    override val label: String,
) : FrameyBottomNavigationItem {
    Home(R.drawable.ic_bottom_nav_home, R.drawable.ic_bottom_nav_home_selected, "홈"),
    Library(R.drawable.ic_bottom_nav_library, R.drawable.ic_bottom_nav_library_selected, "보관함"),
    Profile(R.drawable.ic_bottom_nav_profile, R.drawable.ic_bottom_nav_profile_selected, "프로필"),
}

@Preview(showBackground = true)
@Composable
private fun FrameyBottomNavigationPreview() {
    FrameyTheme {
        FrameyBottomNavigation(
            items = PreviewTab.entries,
            selectedItem = PreviewTab.Home,
            onItemSelected = {}
        )
    }
}