package com.ravi.practical5.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ravi.practical5.data.local.dao.MenuDao
import com.ravi.practical5.data.local.dao.OrderDao
import com.ravi.practical5.data.local.dao.TableDao
import com.ravi.practical5.data.local.entity.MenuItemEntity
import com.ravi.practical5.data.local.entity.OrderEntity
import com.ravi.practical5.data.local.entity.OrderItemEntity
import com.ravi.practical5.data.local.entity.RestaurantTableEntity

/**
 * Thread-safe Singleton Room Database containing tables, menu items, orders, and order items.
 */
@Database(
    entities = [
        RestaurantTableEntity::class,
        MenuItemEntity::class,
        OrderEntity::class,
        OrderItemEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class RestaurantDatabase : RoomDatabase() {

    abstract fun tableDao(): TableDao
    abstract fun menuDao(): MenuDao
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile
        private var INSTANCE: RestaurantDatabase? = null

        fun getDatabase(context: Context): RestaurantDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RestaurantDatabase::class.java,
                    "restaurant_table_manager_db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
