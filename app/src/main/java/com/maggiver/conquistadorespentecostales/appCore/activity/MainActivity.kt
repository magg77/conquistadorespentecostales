package com.maggiver.conquistadorespentecostales.appCore.activity

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.maggiver.conquistadorespentecostales.appCore.navigation.NavigationGraphMasterApp
import com.maggiver.conquistadorespentecostales.appCore.navigation.navigationGraphAuth
import com.maggiver.conquistadorespentecostales.appCore.navigation.routes.RootGraph
import com.maggiver.conquistadorespentecostales.appCore.theme.CongresoDTO26Theme
import com.maggiver.conquistadorespentecostales.auth.presentation.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity(), ActivityCallback {

    private val authViewModel by viewModels<AuthViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CongresoDTO26Theme {

                val contextLocal = LocalContext.current
                val navController = rememberNavController()
                //val authViewModel: AuthViewModel by viewModels()


                /*NavHost(
                    navController = navController,
                    startDestination = RootGraph.ROOT_ROUTE_MAIN,
                    route = RootGraph.ROOT_DESTINATION_MAIN
                ) {
                    navigationGraphAuth(navController = navController, authViewModel)

                    composable(route = RootGraph.ROOT_ROUTE_MAIN) {
                        NavigationGraphMasterApp()
                    }
                }*/

                NavHost(
                    navController = navController,
                    startDestination = RootGraph.ROOT_DESTINATION_AUTH,
                    route = RootGraph.ROOT_ROUTE_AUTH
                ) {
                    navigationGraphAuth(navController = navController, authViewModel)

                    composable(route = RootGraph.ROOT_ROUTE_MAIN) {
                        NavigationGraphMasterApp(this@MainActivity)
                    }
                }


                /*Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                )*/


            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()

        /*
        authViewModel.onDestroyEvent()*/

        /*lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                authViewModel.activity.observe(this@MainActivity){
                    Log.i("life", "run activiti ***")
                }
            }
        }*/


        /*Log.i("life", "On Destroy active activity ***")

        val workRequest = OneTimeWorkRequestBuilder<DeleteEmailRegisterFailedWorker>()
            .setInitialDelay(1, TimeUnit.MILLISECONDS)
            .setBackoffCriteria(
                backoffPolicy = BackoffPolicy.LINEAR,
                backoffDelay = 1,
                timeUnit = TimeUnit.SECONDS
            )
            .build()
        WorkManager.getInstance(application.applicationContext).enqueue(workRequest)*/

    }

    override fun finishActivity() {
        Log.i("lifeACTIVITY", "finish activity ***")
        finish()
    }


}

interface ActivityCallback {
    fun finishActivity()
}
