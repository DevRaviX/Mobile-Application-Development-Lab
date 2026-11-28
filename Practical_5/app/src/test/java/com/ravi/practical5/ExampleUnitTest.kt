package com.ravi.practical5

import com.ravi.practical5.data.local.entity.OrderItemEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun orderTotalCalculation_isAccurate() {
        val items = listOf(
            OrderItemEntity(id = 1, orderId = 1, menuItemId = 1, itemName = "Paneer Tikka", unitPrice = 240.0, quantity = 2),
            OrderItemEntity(id = 2, orderId = 1, menuItemId = 2, itemName = "Masala Chai", unitPrice = 50.0, quantity = 3)
        )
        val total = items.sumOf { it.unitPrice * it.quantity }
        assertEquals(630.0, total, 0.001)
    }
}
