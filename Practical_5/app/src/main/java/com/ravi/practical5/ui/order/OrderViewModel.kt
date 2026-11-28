package com.ravi.practical5.ui.order

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ravi.practical5.data.local.entity.MenuItemEntity
import com.ravi.practical5.data.local.entity.OrderItemEntity
import com.ravi.practical5.data.local.entity.RestaurantTableEntity
import com.ravi.practical5.data.repository.RestaurantRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class OrderUiState(
    val table: RestaurantTableEntity? = null,
    val orderItems: List<OrderItemEntity> = emptyList(),
    val menuItems: List<MenuItemEntity> = emptyList(),
    val totalBill: Double = 0.0
)

class OrderViewModel(
    private val tableId: Int,
    private val repository: RestaurantRepository
) : ViewModel() {

    val uiState: StateFlow<OrderUiState> = combine(
        repository.observeTable(tableId),
        repository.observeActiveOrderItems(tableId),
        repository.observeMenuItems()
    ) { table, orderItems, menuItems ->
        val total = orderItems.sumOf { it.unitPrice * it.quantity }
        OrderUiState(
            table = table,
            orderItems = orderItems,
            menuItems = menuItems,
            totalBill = total
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = OrderUiState()
    )

    fun addMenuItem(menuItem: MenuItemEntity) {
        viewModelScope.launch {
            repository.addMenuItemToTableOrder(tableId = tableId, menuItem = menuItem)
        }
    }

    fun incrementItem(item: OrderItemEntity) {
        viewModelScope.launch {
            repository.incrementOrderItem(item)
        }
    }

    fun decrementItem(item: OrderItemEntity) {
        viewModelScope.launch {
            repository.decrementOrderItem(tableId = tableId, item = item)
        }
    }

    fun checkout(onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.checkoutTable(tableId = tableId)
            onComplete()
        }
    }
}

class OrderViewModelFactory(
    private val tableId: Int,
    private val repository: RestaurantRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OrderViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return OrderViewModel(tableId = tableId, repository = repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
