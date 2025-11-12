package com.example.wishlistapp

import androidx.room.Database
import androidx.room.RoomDatabase
import wishlist.Wish

@Database(entities = [Wish::class], version = 1, exportSchema = false)
abstract class wishdatabase : RoomDatabase() {
    abstract fun wishdao(): wishDao
}
