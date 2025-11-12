package com.example.wishlistapp

import android.content.Context
import androidx.room.Room


object graph {
    lateinit var database: wishdatabase

    val wishrepositly by lazy {
        wishrepositly(wishdao = database.wishdao())
    }

    fun providecontext(context: Context) {
        // Ensure applicationContext is used
        database = Room.databaseBuilder(
            context.applicationContext, // Use applicationContext to prevent context leaks
            wishdatabase::class.java,
            "WishDB"
        ).build()
    }
}

