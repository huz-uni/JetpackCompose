package com.huz.jetpackcompose.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.huz.jetpackcompose.ui.navigation.AppBottomNavigationBar
import com.huz.jetpackcompose.ui.navigation.AppNavigation
import com.huz.jetpackcompose.ui.navigation.BottomNavItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScaffold() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Find the title for the current route
    val currentScreen = listOf(
        BottomNavItem.Home,
        BottomNavItem.Search,
        BottomNavItem.Add,
        BottomNavItem.Notifications,
        BottomNavItem.Profile
    ).find { it.route == currentRoute }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = currentScreen?.title ?: "App") }, // Show current screen title or default
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            AppBottomNavigationBar(
                navController = navController,
                items = listOf(
                    BottomNavItem.Home,
                    BottomNavItem.Search,
                    BottomNavItem.Add,
                    BottomNavItem.Notifications,
                    BottomNavItem.Profile
                )
            )
        }
    ) { innerPadding ->
        // AppNavigation will host the NavHost and define the routes
        AppNavigation(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
