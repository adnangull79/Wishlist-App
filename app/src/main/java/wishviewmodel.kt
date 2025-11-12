import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wishlistapp.graph
import com.example.wishlistapp.wishrepositly
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import wishlist.Wish

class wishviewmodel(private val wishrepositly:
                    wishrepositly = graph.wishrepositly)
    :ViewModel() {
    var wishtitlestate by mutableStateOf("")
    var wishdiscriptionstate by mutableStateOf("")

    fun ontittlechange(newwish:String){
        wishtitlestate=newwish

    }
    fun ondiscriptionchange(newwish:String){
        wishdiscriptionstate=newwish

    }


    lateinit var getallwishes:Flow<List<Wish>>
    init {
        viewModelScope.launch(Dispatchers.IO){
            getallwishes=wishrepositly.getwishes()
        }
    }

    fun addwish(wish: Wish){
        viewModelScope.launch (Dispatchers.IO){
            wishrepositly.addwish(wish)
        }
    }
    fun updatewish(wish: Wish){
        viewModelScope.launch (Dispatchers.IO){
            wishrepositly.updatewish(wish)
        }
    }
    fun deletewish(wish: Wish){
        viewModelScope.launch (Dispatchers.IO){
            wishrepositly.deletewish(wish)
        }
    }
    fun getwishbyid(id:Long):Flow<Wish>{
        return wishrepositly.getwishebuid(id)
    }
}