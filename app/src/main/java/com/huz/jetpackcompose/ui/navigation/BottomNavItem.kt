package com.huz.jetpackcompose.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem(
        route = "home",
        title = "Home",
        icon = Icons.Filled.Home
    )

    object Search : BottomNavItem(
        route = "search",
        title = "Search",
        icon = Icons.Filled.Search
    )

    object Add : BottomNavItem(
        route = "add",
        title = "Add",
        icon = Icons.Filled.AddCircle // Using AddCircle as a placeholder for a central FAB-like icon
    )

    object Notifications : BottomNavItem(
        route = "notifications",
        title = "Notifications",
        icon = Icons.Filled.Notifications
    )

    object Profile : BottomNavItem(
        route = "profile",
        title = "Profile",
        icon = Icons.Filled.Person
    )
}
