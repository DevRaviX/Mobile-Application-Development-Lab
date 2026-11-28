package com.ravi.practical5.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ravi.practical5.data.local.entity.MenuItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for CRUD operations on restaurant menu items.
 */
@Dao
interface MenuDao {

    @Query("SELECT * FROM menu_items ORDER BY category ASC, name ASC")
    fun observeAllMenuItems(): Flow<List<MenuItemEntity>>

    @Query("SELECT COUNT(*) FROM menu_items")
    suspend fun countMenuItems(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMenuItem(item: MenuItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<MenuItemEntity>)

    @Delete
    suspend fun deleteMenuItem(item: MenuItemEntity)
}
