package com.ravi.practical3.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe serializable route hierarchy for Jetpack Navigation Compose.
 */
@Serializable
sealed class NavRoutes {

    @Serializable
    data object Login : NavRoutes()

    @Serializable
    data class Welcome(val userName: String) : NavRoutes()

    @Serializable
    data class Home(val userName: String) : NavRoutes()

    @Serializable
    data class Profile(
        val userId: Int,
        val email: String,
        val isVerified: Boolean
    ) : NavRoutes()
}
