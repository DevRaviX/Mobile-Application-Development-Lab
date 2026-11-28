package com.ravi.practical3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.ravi.practical3.navigation.screens.HomeScreen
import com.ravi.practical3.navigation.screens.LoginScreen
import com.ravi.practical3.navigation.screens.ProfileScreen
import com.ravi.practical3.navigation.screens.WelcomeScreen

/**
 * Centralized Navigation Graph using Type-Safe Kotlinx Serialization routes
 * and callback-based state hoisting.
 */
@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.Login
    ) {
        composable<NavRoutes.Login> {
            LoginScreen(
                onLoginSuccess = { userName ->
                    navController.navigate(NavRoutes.Welcome(userName = userName)) {
                        popUpTo<NavRoutes.Login> {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoutes.Welcome> { backStackEntry ->
            val routeData = backStackEntry.toRoute<NavRoutes.Welcome>()
            WelcomeScreen(
                userName = routeData.userName,
                onProceedToHome = {
                    navController.navigate(NavRoutes.Home(userName = routeData.userName)) {
                        popUpTo<NavRoutes.Welcome> {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoutes.Home> { backStackEntry ->
            val routeData = backStackEntry.toRoute<NavRoutes.Home>()
            HomeScreen(
                userName = routeData.userName,
                onOpenProfile = {
                    navController.navigate(
                        NavRoutes.Profile(
                            userId = 524410027,
                            email = "ravi.gupta@nitkkr.ac.in",
                            isVerified = true
                        )
                    )
                },
                onLogout = {
                    navController.navigate(NavRoutes.Login) {
                        popUpTo<NavRoutes.Home> {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoutes.Profile> { backStackEntry ->
            val profile = backStackEntry.toRoute<NavRoutes.Profile>()
            ProfileScreen(
                userId = profile.userId,
                email = profile.email,
                isVerified = profile.isVerified,
                onBackToHome = {
                    navController.popBackStack()
                }
            )
        }
    }
}
