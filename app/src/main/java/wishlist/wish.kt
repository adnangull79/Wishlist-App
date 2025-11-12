package wishlist

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Wish")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id:Long=0L,
    @ColumnInfo(name = "Wish_tittle")
    val tittle:String="",
    @ColumnInfo(name = "Wish_Discription")
    val discription:String=""
)
object dummywish{
    val wishlist= listOf(
        Wish(tittle = "become a android developer",
            discription = "to become a succesfull andriod developer"),
        Wish(tittle = "become a android developer",
            discription = "to become a succesfull andriod developer"),
        Wish(tittle = "become a android developer",
            discription = "to become a succesfull andriod developer"),
        Wish(tittle = "become a android developer",
            discription = "to become a succesfull andriod developer")

    )
}