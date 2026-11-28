package com.ravi.practical5.data.local

import com.ravi.practical5.data.local.dao.MenuDao
import com.ravi.practical5.data.local.dao.TableDao
import com.ravi.practical5.data.local.entity.MenuItemEntity
import com.ravi.practical5.data.local.entity.RestaurantTableEntity

/**
 * Populates initial restaurant tables and sample menu items on first launch.
 */
object DatabaseSeeder {

    suspend fun seedIfEmpty(tableDao: TableDao, menuDao: MenuDao) {
        if (tableDao.countTables() == 0) {
            tableDao.insertAll(
                listOf(
                    RestaurantTableEntity(tableNumber = 1, seatingCapacity = 2),
                    RestaurantTableEntity(tableNumber = 2, seatingCapacity = 4),
                    RestaurantTableEntity(tableNumber = 3, seatingCapacity = 4),
                    RestaurantTableEntity(tableNumber = 4, seatingCapacity = 6),
                    RestaurantTableEntity(tableNumber = 5, seatingCapacity = 2),
                    RestaurantTableEntity(tableNumber = 6, seatingCapacity = 8)
                )
            )
        }

        if (menuDao.countMenuItems() == 0) {
            menuDao.insertAll(
                listOf(
                    MenuItemEntity(name = "Paneer Tikka", price = 240.0, category = "Starters"),
                    MenuItemEntity(name = "Crispy Corn", price = 180.0, category = "Starters"),
                    MenuItemEntity(name = "Dal Makhani", price = 290.0, category = "Main Course"),
                    MenuItemEntity(name = "Butter Naan", price = 60.0, category = "Main Course"),
                    MenuItemEntity(name = "Veg Dum Biryani", price = 320.0, category = "Main Course"),
                    MenuItemEntity(name = "Masala Chai", price = 50.0, category = "Beverages"),
                    MenuItemEntity(name = "Fresh Lime Soda", price = 90.0, category = "Beverages"),
                    MenuItemEntity(name = "Gulab Jamun", price = 110.0, category = "Desserts")
                )
            )
        }
    }
}
