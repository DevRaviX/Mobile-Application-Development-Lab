package com.ravi.practical5.data.repository

import com.ravi.practical5.data.local.DatabaseSeeder
import com.ravi.practical5.data.local.RestaurantDatabase
import com.ravi.practical5.data.local.dao.TableTotalTuple
import com.ravi.practical5.data.local.entity.MenuItemEntity
import com.ravi.practical5.data.local.entity.OrderEntity
import com.ravi.practical5.data.local.entity.OrderItemEntity
import com.ravi.practical5.data.local.entity.RestaurantTableEntity
import kotlinx.coroutines.flow.Flow

/**
 * Repository mediating between Room DAOs and ViewModels.
 */
class RestaurantRepository(database: RestaurantDatabase) {

    private val tableDao = database.tableDao()
    private val menuDao = database.menuDao()
    private val orderDao = database.orderDao()

    fun observeTables(): Flow<List<RestaurantTableEntity>> = tableDao.observeAllTables()

    fun observeTable(tableId: Int): Flow<RestaurantTableEntity?> = tableDao.observeTableById(tableId)

    fun observeMenuItems(): Flow<List<MenuItemEntity>> = menuDao.observeAllMenuItems()

    fun observeActiveOrderItems(tableId: Int): Flow<List<OrderItemEntity>> =
        orderDao.observeActiveItemsForTable(tableId)

    fun observeActiveTableTotals(): Flow<List<TableTotalTuple>> =
        orderDao.observeActiveTotalsByTable()

    suspend fun ensureSeeded() {
        DatabaseSeeder.seedIfEmpty(tableDao, menuDao)
    }

    suspend fun addTable(tableNumber: Int, seatingCapacity: Int) {
        tableDao.insertTable(
            RestaurantTableEntity(
                tableNumber = tableNumber,
                seatingCapacity = seatingCapacity
            )
        )
    }

    suspend fun deleteTable(table: RestaurantTableEntity) {
        tableDao.deleteTable(table)
    }

    suspend fun addMenuItem(name: String, price: Double, category: String) {
        menuDao.insertMenuItem(
            MenuItemEntity(name = name, price = price, category = category)
        )
    }

    suspend fun deleteMenuItem(item: MenuItemEntity) {
        menuDao.deleteMenuItem(item)
    }

    suspend fun addMenuItemToTableOrder(tableId: Int, menuItem: MenuItemEntity) {
        val activeOrder = orderDao.getActiveOrderForTable(tableId)
        val orderId = activeOrder?.id ?: orderDao.insertOrder(
            OrderEntity(tableId = tableId, status = "ACTIVE")
        ).toInt()

        tableDao.updateOccupancy(tableId = tableId, occupied = true)

        val existingItem = orderDao.getOrderItem(orderId = orderId, menuItemId = menuItem.id)
        if (existingItem != null) {
            orderDao.updateOrderItem(existingItem.copy(quantity = existingItem.quantity + 1))
        } else {
            orderDao.insertOrderItem(
                OrderItemEntity(
                    orderId = orderId,
                    menuItemId = menuItem.id,
                    itemName = menuItem.name,
                    unitPrice = menuItem.price,
                    quantity = 1
                )
            )
        }
    }

    suspend fun incrementOrderItem(item: OrderItemEntity) {
        orderDao.updateOrderItem(item.copy(quantity = item.quantity + 1))
    }

    suspend fun decrementOrderItem(tableId: Int, item: OrderItemEntity) {
        if (item.quantity > 1) {
            orderDao.updateOrderItem(item.copy(quantity = item.quantity - 1))
        } else {
            orderDao.deleteOrderItem(item)
            if (orderDao.countOrderItems(item.orderId) == 0) {
                orderDao.completeOrder(item.orderId)
                tableDao.updateOccupancy(tableId = tableId, occupied = false)
            }
        }
    }

    suspend fun checkoutTable(tableId: Int) {
        val activeOrder = orderDao.getActiveOrderForTable(tableId)
        if (activeOrder != null) {
            orderDao.completeOrder(activeOrder.id)
        }
        tableDao.updateOccupancy(tableId = tableId, occupied = false)
    }
}
