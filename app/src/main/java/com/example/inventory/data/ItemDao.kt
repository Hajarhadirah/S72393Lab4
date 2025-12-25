package com.example.inventory.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {

    // Add a new item
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: Item)

    // Update existing item
    @Update
    suspend fun update(item: Item)

    // Delete an item
    @Delete
    suspend fun delete(item: Item)

    // Get one item by id
    @Query("SELECT * FROM items WHERE id = :id")
    fun getItem(id: Int): Flow<Item?>

    // Get all items
    @Query("SELECT * FROM items ORDER BY name ASC")
    fun getAllItems(): Flow<List<Item>>
}
