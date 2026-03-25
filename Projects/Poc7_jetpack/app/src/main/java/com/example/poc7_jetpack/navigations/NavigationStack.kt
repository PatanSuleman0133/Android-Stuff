package com.example.poc7_jetpack.navigations

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.poc7_jetpack.ui.screens.ThemeSwitcherScreen
import com.example.poc7_jetpack.ui.screens.ThirdScreen
import com.example.poc7_jetpack.ui.screens.UserListScreen
import com.example.poc7_jetpack.viewmodel.UserViewModel


sealed class Screen(val route: String) {
    object ThemeSwitcherScreen : Screen("themeSwitcher")
    object UserListScreen : Screen("userListScreen")
    object ThirdScreen : Screen("thirdScreen")
}



@Composable
fun NavigationStack(
    navController: NavHostController,
    userViewModel: UserViewModel,
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ThemeSwitcherScreen.route,
        modifier = modifier
    ) {
        composable(Screen.ThemeSwitcherScreen.route) {
            ThemeSwitcherScreen(
                isDarkTheme = isDarkTheme,
                onThemeToggle = onThemeToggle,
                navController = navController,
                modifier = modifier
            )
        }
        composable(Screen.UserListScreen.route) {
            UserListScreen(viewModel = userViewModel,navController=navController)
        }
        composable(
            route = Screen.ThirdScreen.route + "?text={text}",
            arguments = listOf(
                navArgument("text") {
                    type = NavType.StringType
                    nullable = true
                }
            )
        ) { backStackEntry ->
            ThirdScreen(
                text = backStackEntry.arguments?.getString("text"),
                navController = navController
            )
        }
    }
}

