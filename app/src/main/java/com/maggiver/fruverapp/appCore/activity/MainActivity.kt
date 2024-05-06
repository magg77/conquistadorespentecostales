package com.maggiver.fruverapp.appCore.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.maggiver.fruverapp.appCore.navigation.navigationGraphAuth
import com.maggiver.fruverapp.appCore.navigation.routes.RootGraph
import com.maggiver.fruverapp.appCore.theme.FruverAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FruverAppTheme {

                val contextLocal = LocalContext.current
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = RootGraph.ROOT_DESTINATION_AUTH,
                    route = RootGraph.ROOT_ROUTE_AUTH
                ) {
                    navigationGraphAuth(navController = navController)

                    composable(route = RootGraph.ROOT_ROUTE_MAIN) {
                        //NavigationGraphMasterApp()
                    }
                }


                /*Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                )*/


            }
        }
    }
}
