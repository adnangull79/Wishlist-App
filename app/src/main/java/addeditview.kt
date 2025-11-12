import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Scaffold

import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.rememberScaffoldState

import androidx.compose.material3.Label
import androidx.compose.material3.OutlinedTextField




import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import androidx.room.util.TableInfo
import com.example.wishlistapp.R
import kotlinx.coroutines.launch
import wishlist.Wish

@Composable
fun addeditview(
    navController: NavController,
    id:Long,
    viewModel: wishviewmodel
){
    val scope= rememberCoroutineScope()
    val snakbar= remember {
        mutableStateOf("")
    }
    val scafoldstate= rememberScaffoldState()

    if (id!=0L){
        val wish=viewModel.getwishbyid(id)
            .collectAsState(initial=Wish(0L,"",""))
        viewModel.wishtitlestate=wish.value.tittle
        viewModel.wishdiscriptionstate=wish.value.discription
    }else{
        viewModel.wishtitlestate=""
        viewModel.wishdiscriptionstate=""

    }

    ///val context = LocalContext.current
    Scaffold(
        scaffoldState = scafoldstate,


        topBar = {topbar(tittle =
        if (id!=0L) stringResource(id = R.string.update)
        else stringResource(id = R.string.new_wish)
        ){
            navController.navigateUp()
        }},
        modifier = Modifier.padding(top = 25.dp))
    {
        Column(modifier = Modifier.padding(it), horizontalAlignment = Alignment.CenterHorizontally) {

            Spacer(modifier = Modifier.height(10.dp))
            textfields(value = viewModel.wishtitlestate,
                label = "Tittle," ,
                onVlaueChange ={ viewModel.ontittlechange(it)}
            )

            textfields(value = viewModel.wishdiscriptionstate,
                label = "Discription," ,
                onVlaueChange ={ viewModel.ondiscriptionchange(it)}
            )

            Button(onClick = {
                if(viewModel.wishtitlestate.isNotEmpty()&& viewModel
                    .wishdiscriptionstate.isNotEmpty()){
                    if(id!=0L){
                        viewModel.updatewish(
                            Wish(
                                id=id,
                                tittle = viewModel.wishtitlestate.trim()
                                , discription = viewModel.wishdiscriptionstate.trim()
                            )
                        )
                    }
                    else{
                        //update
                        viewModel.addwish(
                            Wish(
                                tittle = viewModel.wishtitlestate.trim(),
                                discription = viewModel.wishdiscriptionstate.trim()
                            )
                        )
                        snakbar.value="wish has been created"
                    }


                }
                else{
                    snakbar.value="enter somting in the fields"

                }
                scope.launch {

                    scafoldstate.snackbarHostState.showSnackbar(snakbar.value)

                    navController.navigateUp()
                }
            }, colors = ButtonDefaults.buttonColors(
                backgroundColor = Color(0xFF05e1c6)  // Set background color
            )
            ) {
                Text(text = if (id!=0L) stringResource(id = R.string.update)
                else stringResource(id = R.string.new_wish))
            }

        }


    }
}

@Composable
fun textfields(
    value:String,
    label:String,
    onVlaueChange:(String)->Unit
){
    OutlinedTextField(value=value,
        onValueChange = onVlaueChange,
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        label= { Text(text = label) },
        colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
            unfocusedLabelColor = Color.Gray,
            focusedLabelColor = Color.Green,
            unfocusedBorderColor = Color.Gray,
            focusedBorderColor = Color.Green
        )
    )


}