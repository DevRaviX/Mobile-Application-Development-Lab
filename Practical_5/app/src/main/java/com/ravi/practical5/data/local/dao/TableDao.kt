package com.ravi.practical5.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ravi.practical5.data.local.entity.RestaurantTableEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for managing restaurant floor-plan tables.
 */
@Dao
interface TableDao {

    @Query("SELECT * FROM restaurant_tables ORDER BY tableNumber ASC")
    fun observeAllTables(): Flow<List<RestaurantTableEntity>>

    @Query("SELECT * FROM restaurant_tables WHERE id = :tableId LIMIT 1")
    fun observeTableById(tableId: Int): Flow<RestaurantTableEntity?>

    @Query("SELECT COUNT(*) FROM restaurant_tables")
    suspend fun countTables(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTable(table: RestaurantTableEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tables: List<RestaurantTableEntity>)

    @Query("UPDATE restaurant_tables SET isOccupied = :occupied WHERE id = :tableId")
    suspend fun updateOccupancy(tableId: Int, occupied: Boolean)

    @Delete
    suspend fun deleteTable(table: RestaurantTableEntity)
}
