package com.example.wishlistapp

import android.app.Application

class Wishapp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize Room database
        graph.providecontext(this) // Ensure database is initialized properly
    }
}