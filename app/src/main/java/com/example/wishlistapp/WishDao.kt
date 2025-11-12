package com.example.wishlistapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import wishlist.Wish

@Dao
interface wishDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addwish(wishitem: Wish)

    @Query("SELECT * FROM Wish")
    fun getallwish(): Flow<List<Wish>>

    @Update
    suspend fun updatewish(wishitem: Wish)

    @Delete
    suspend fun deletewish(wishitem: Wish)

    @Query("SELECT * FROM Wish WHERE id = :id")
    fun getwishbyid(id: Long): Flow<Wish>
}
