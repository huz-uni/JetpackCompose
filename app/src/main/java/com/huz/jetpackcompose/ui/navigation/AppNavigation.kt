package com.huz.jetpackcompose.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.huz.jetpackcompose.ui.home.HomeScreen // Your existing HomeScreen with LazyColumn
import com.huz.jetpackcompose.ui.AddScreen
import com.huz.jetpackcompose.ui.NotificationsScreen
import com.huz.jetpackcompose.ui.ProfileScreen
import com.huz.jetpackcompose.ui.SearchScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
        modifier = modifier
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen() // This is your screen with the LazyColumn
        }
        composable(BottomNavItem.Search.route) {
            SearchScreen()
        }
        composable(BottomNavItem.Add.route) {
            AddScreen()
        }
        composable(BottomNavItem.Notifications.route) {
            NotificationsScreen()
        }
        composable(BottomNavItem.Profile.route) {
            ProfileScreen()
        }
    }
}
