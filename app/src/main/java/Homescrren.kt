import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign


import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.wishlistapp.R
import wishlist.Wish
import wishlist.dummywish


@Composable
fun home(navController: NavController,
         viewModel: wishviewmodel){
    val localcontext= LocalContext.current

    Scaffold(
        topBar = {topbar(tittle = "Wishlist",{
            Toast.makeText(localcontext, "backbuttoon", Toast.LENGTH_SHORT).show()
        })},
        modifier = Modifier.padding(top = 25.dp),
        floatingActionButton = {
            FloatingActionButton(onClick = {
                navController.navigate(screens.addeditscreen.route + "/0L")
            },
                backgroundColor = Color.DarkGray,
                contentColor = colorResource(R.color.custom_color),
                modifier = Modifier.padding(end = 24.dp, bottom = 48.dp)
            )
            {
                Icon(imageVector = Icons.Default.Add, contentDescription = null)

            }
        }
    ) {
        val wishlist=viewModel.getallwishes.collectAsState(listOf())
        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(it)) {
            items(wishlist.value){
                wish-> wishitem(wish =wish, viewModel = viewModel, onclick =
            {
                 val id=wish.id
                    navController.navigate(screens.addeditscreen.route + "/$id")})
            }
        }
            }

        }


@Composable
fun wishitem(wish: Wish, onclick:()-> Unit, viewModel: wishviewmodel
             ){
    Card(modifier = Modifier.fillMaxWidth()
        .padding(top = 8.dp, start = 8.dp, end = 8.dp).clickable {
        onclick()


    }, elevation = 10.dp,
        backgroundColor = colorResource(R.color.custom_color)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = wish.tittle, fontWeight = FontWeight.ExtraBold,
                color = Color.Black, modifier = Modifier.fillMaxWidth().padding(3.dp),
                maxLines = 1)

            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween) {

                Text(text = wish.discription, color = Color.DarkGray,modifier = Modifier
                    .weight(0.85f),textAlign = TextAlign.Justify)
                IconButton(onClick = { viewModel.deletewish(wish) },modifier = Modifier
                    .weight(0.15f).size(25.dp)) {
                    Icon(Icons.Default.Delete, contentDescription = null)
                }
            }


        }
    }
}