package com.example.wishlistapp

import kotlinx.coroutines.flow.Flow
import wishlist.Wish

class wishrepositly(private val wishdao: wishDao) {
    suspend fun addwish(wish: Wish) {
        wishdao.addwish(wish)
    }
    fun getwishes(): Flow<List<Wish>> = wishdao.getallwish()
    suspend fun updatewish(wish: Wish) {
        wishdao.updatewish(wish)
    }
    suspend fun deletewish(wish: Wish) {
        wishdao.deletewish(wish)
    }
    fun getwishebuid(id: Long): Flow<Wish> {
        return wishdao.getwishbyid(id)
    }
}
