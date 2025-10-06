package com.example.shopinglist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.shopinglist.ui.home.ShoppingListScreen
import com.example.shopinglist.ui.profile.ProfileScreen
import com.example.shopinglist.ui.setting.SettingScreen
import androidx.compose.material3.DrawerState

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Home")
    object Profile : Screen("profile", "Profile")
    object Setting : Screen("setting", "Setting")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    drawerState: DrawerState,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            ShoppingListScreen(drawerState)
        }
        composable(Screen.Profile.route) {
            ProfileScreen()
        }
        composable(Screen.Setting.route) {
            SettingScreen()
        }
    }
}
