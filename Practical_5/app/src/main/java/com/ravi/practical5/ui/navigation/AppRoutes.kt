package com.ravi.practical5.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe serializable navigation routes for the Restaurant Table Management App.
 */
@Serializable
sealed class AppRoutes {

    @Serializable
    data object TablesRoute : AppRoutes()

    @Serializable
    data object MenuRoute : AppRoutes()

    @Serializable
    data class OrderRoute(val tableId: Int) : AppRoutes()
}
