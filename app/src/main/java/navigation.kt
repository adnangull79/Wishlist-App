import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun navigation(viewModel: wishviewmodel= viewModel(),
               navController: NavHostController= rememberNavController()){
    NavHost(navController=navController,
        startDestination = screens.homescreen.route) {
        composable(screens.homescreen.route){
            home(navController,viewModel)
        }
        composable(screens.addeditscreen.route + "/{id}",
            arguments = listOf(navArgument("id"){
                type= NavType.LongType
                nullable=false
                defaultValue=0L
            })
        ){entry->

            val id=if(entry.arguments !=null) entry.arguments!!.getLong("id") else 0L
            addeditview(id = id,navController = navController,
                viewModel=viewModel)
        }

    }
}