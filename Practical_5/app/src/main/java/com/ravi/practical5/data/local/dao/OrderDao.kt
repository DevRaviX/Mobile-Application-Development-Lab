package com.ravi.practical5.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.ravi.practical5.data.local.entity.OrderEntity
import com.ravi.practical5.data.local.entity.OrderItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object managing Orders and OrderItems in Room SQLite.
 */
@Dao
interface OrderDao {

    @Query("SELECT * FROM orders WHERE tableId = :tableId AND status = 'ACTIVE' LIMIT 1")
    suspend fun getActiveOrderForTable(tableId: Int): OrderEntity?

    @Query("SELECT * FROM orders WHERE tableId = :tableId AND status = 'ACTIVE' LIMIT 1")
    fun observeActiveOrderForTable(tableId: Int): Flow<OrderEntity?>

    @Query(
        """
        SELECT oi.* FROM order_items oi
        INNER JOIN orders o ON oi.orderId = o.id
        WHERE o.tableId = :tableId AND o.status = 'ACTIVE'
        ORDER BY oi.id ASC
        """
    )
    fun observeActiveItemsForTable(tableId: Int): Flow<List<OrderItemEntity>>

    @Query(
        """
        SELECT o.tableId AS tableId, COALESCE(SUM(oi.unitPrice * oi.quantity), 0.0) AS totalAmount
        FROM orders o
        LEFT JOIN order_items oi ON oi.orderId = o.id
        WHERE o.status = 'ACTIVE'
        GROUP BY o.tableId
        """
    )
    fun observeActiveTotalsByTable(): Flow<List<TableTotalTuple>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderEntity): Long

    @Query("UPDATE orders SET status = 'COMPLETED' WHERE id = :orderId")
    suspend fun completeOrder(orderId: Int)

    @Query("SELECT * FROM order_items WHERE orderId = :orderId AND menuItemId = :menuItemId LIMIT 1")
    suspend fun getOrderItem(orderId: Int, menuItemId: Int): OrderItemEntity?

    @Query("SELECT COUNT(*) FROM order_items WHERE orderId = :orderId")
    suspend fun countOrderItems(orderId: Int): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrderItem(item: OrderItemEntity): Long

    @Update
    suspend fun updateOrderItem(item: OrderItemEntity)

    @Delete
    suspend fun deleteOrderItem(item: OrderItemEntity)
}

data class TableTotalTuple(
    val tableId: Int,
    val totalAmount: Double
)
