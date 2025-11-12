import android.icu.text.CaseMap.Title
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wishlistapp.R

@Composable
fun topbar(tittle:String,
           onBacknavclick:()->Unit={}
){
    val navigationIcon: @Composable () -> Unit = {
        if (!tittle.contains("Wishlist")){
            IconButton(onClick = {onBacknavclick()}) {

                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null, tint = Color.White)
            }

        }else{
            null

        }

    }


    TopAppBar(title={

        Text(text = tittle, color = Color.White
            , fontSize = 24.sp, modifier = Modifier
            .heightIn(24.dp))


    },elevation=3.dp
        , backgroundColor = colorResource(id = R.color.teal_700),
        navigationIcon = navigationIcon
    )



}