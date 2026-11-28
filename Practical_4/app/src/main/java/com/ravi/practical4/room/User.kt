package com.ravi.practical4.room

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity representing a row in the "users" SQLite table.
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val age: Int
)
