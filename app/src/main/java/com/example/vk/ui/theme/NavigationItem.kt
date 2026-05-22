package com.example.vk.ui.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.vk.R

sealed class NavigationItem(
    val titleResDd: Int,
    val icon: ImageVector
) {
    object Home :
        NavigationItem(
            titleResDd = R.string.navigation_item_home,
            icon = Icons.Outlined.Home
        )

    object Favorite :
            NavigationItem(
                titleResDd = R.string.navigation_item_favorite,
                icon = Icons.Outlined.Favorite
            )

    object Profile :
            NavigationItem(
                titleResDd = R.string.navigation_item_profile,
                icon = Icons.Outlined.Person
            )
}