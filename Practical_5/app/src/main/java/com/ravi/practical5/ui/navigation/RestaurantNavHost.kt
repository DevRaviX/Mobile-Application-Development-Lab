package com.ravi.practical5.ui.navigation

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.TableRestaurant
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.ravi.practical5.data.local.RestaurantDatabase
import com.ravi.practical5.data.repository.RestaurantRepository
import com.ravi.practical5.ui.menu.MenuScreen
import com.ravi.practical5.ui.menu.MenuViewModel
import com.ravi.practical5.ui.menu.MenuViewModelFactory
import com.ravi.practical5.ui.order.OrderScreen
import com.ravi.practical5.ui.order.OrderViewModel
import com.ravi.practical5.ui.order.OrderViewModelFactory
import com.ravi.practical5.ui.tables.TablesScreen
import com.ravi.practical5.ui.tables.TablesViewModel
import com.ravi.practical5.ui.tables.TablesViewModelFactory

@Composable
fun RestaurantNavHost() {
    val context = LocalContext.current
    val repository = remember {
        RestaurantRepository(RestaurantDatabase.getDatabase(context))
    }
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val showBottomBar = currentDestination?.hasRoute<AppRoutes.OrderRoute>() != true

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDestination?.hasRoute<AppRoutes.TablesRoute>() == true,
                        onClick = {
                            navController.navigate(AppRoutes.TablesRoute) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Default.TableRestaurant, contentDescription = "Tables") },
                        label = { Text("Tables") }
                    )
                    NavigationBarItem(
                        selected = currentDestination?.hasRoute<AppRoutes.MenuRoute>() == true,
                        onClick = {
                            navController.navigate(AppRoutes.MenuRoute) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Default.RestaurantMenu, contentDescription = "Menu") },
                        label = { Text("Menu") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoutes.TablesRoute,
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            composable<AppRoutes.TablesRoute> {
                val vm: TablesViewModel = viewModel(factory = TablesViewModelFactory(repository))
                val state by vm.uiState.collectAsState()
                TablesScreen(
                    uiState = state,
                    onTableClick = { tableId ->
                        navController.navigate(AppRoutes.OrderRoute(tableId = tableId))
                    },
                    onAddTable = vm::addTable,
                    onDeleteTable = { floorItem -> vm.deleteTable(floorItem.table) }
                )
            }

            composable<AppRoutes.MenuRoute> {
                val vm: MenuViewModel = viewModel(factory = MenuViewModelFactory(repository))
                val state by vm.uiState.collectAsState()
                MenuScreen(
                    uiState = state,
                    onSelectCategory = vm::selectCategory,
                    onAddMenuItem = vm::addMenuItem,
                    onDeleteMenuItem = vm::deleteMenuItem
                )
            }

            composable<AppRoutes.OrderRoute> { entry ->
                val args = entry.toRoute<AppRoutes.OrderRoute>()
                val vm: OrderViewModel = viewModel(
                    factory = OrderViewModelFactory(tableId = args.tableId, repository = repository)
                )
                val state by vm.uiState.collectAsState()
                OrderScreen(
                    uiState = state,
                    onAddMenuItem = vm::addMenuItem,
                    onIncrementItem = vm::incrementItem,
                    onDecrementItem = vm::decrementItem,
                    onCheckout = {
                        vm.checkout {
                            Toast.makeText(
                                context,
                                "Bill settled! Table ${state.table?.tableNumber ?: ""} is now Available.",
                                Toast.LENGTH_SHORT
                            ).show()
                            navController.popBackStack()
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
