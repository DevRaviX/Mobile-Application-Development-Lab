package com.ravi.practical5.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity representing a dining table on the restaurant floor plan.
 */
@Entity(tableName = "restaurant_tables")
data class RestaurantTableEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tableNumber: Int,
    val seatingCapacity: Int,
    val isOccupied: Boolean = false
)
