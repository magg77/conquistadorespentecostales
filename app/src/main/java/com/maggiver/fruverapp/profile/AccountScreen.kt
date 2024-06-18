package com.maggiver.fruverapp.profile

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.maggiver.fruverapp.R
import com.maggiver.fruverapp.appCore.valueObject.StateNetwork
import com.maggiver.fruverapp.auth.presentation.AuthViewModel
import kotlinx.coroutines.launch


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 17,junio,2024
 * @COMPAN: Juice
 * @EMAIL: escenariopaloma@gmail.co
 *
 * Todos los derechos de @AUTHOR y de Propiedad Intelectual, son reservados y protegidos por su creador y se phohibe su reprodución, edición, copias, conservación, divulgación y comercialización sin consentimiento escrito.
 * En caso que un tercero haga uso indebidode esta propiedad intelectual, su @AUTHOR, puede ejercer una acción legal indemnizatoria por el uso indebido de sus obras legitimas.
 * solicitando al juez civil que condene al infractor al pago de perjuicios o, de igual forma, interponga una denuncia por ser víctima del delito de violación a los derechos morales, patrimoniales de autor y demas derechos vulnerados
 *
 *
 * Su @AUTHOR GOZA DE LOS DERECHOS DE:
 * @Derechos_de_AUTHOR: El software por ser una obra literaria goza de protección legal desde el momento de su creación.
 * @Derechos_Morales: prerrogativas irrenunciables e inalienables de las que goza el autor legítimo del software que le permite conservar la obra de forma inédita, divulgarla, oponerse a las posibles modificaciones que tenga o retirarla del mercado cuando así lo considere.
 * @Derechos_Patrimoniales: Prerrogativas de carácter económico que le permiten al autor del software obtener provecho económico de todas las utilidades que genere la reproducción o distribución del software.
 *                         pueden ser transferibles a terceros con la autorización del titular del software en virtud de la autonomía de su voluntad, en cuyo caso, el autor o titular de la obra denominado cedente transmite total o parcialmente sus derechos a un tercero a través de un contrato de cesión de derechos.
 * @Derecho_de_transformacion_distribucion_y_reproduccion_de_la_obra: facultad que tiene el titular o autor de un software de realizar cambios totales o parciales al código de su obra; ponerla a disposición del público o autorizar su difusión.
 */

@Composable
fun AccountScreen(
    navigateToStartApp: () -> Unit
) {

    //vars locales
    val authViewModel: AuthViewModel = hiltViewModel<AuthViewModel>()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showLoadingProgress by remember { mutableStateOf(false) }
    val showDialogFullScreen by remember { mutableStateOf(false) }
    var buttonClickNavigate by remember { mutableStateOf(false) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current


    //observables e interaction user
    val buttonCloseSessionAccountEnable by authViewModel.buttonCloseSessionAccountEnable.collectAsStateWithLifecycle()


    //state response request network
    val uiStateResponseAccount =
        authViewModel.uiStateResponseRegister.collectAsStateWithLifecycle().value


    Scaffold(
        modifier = Modifier,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            CircularProgressIndicatorAccountScreen(statusLoading = showLoadingProgress)

            if (buttonClickNavigate) {
                ObserverResponseStatusAccountLogout(
                    uiStateResponseAccount = uiStateResponseAccount,
                    snackbarHostState = snackbarHostState,
                    showLoadingProgress = {
                        Log.i("dialog", "observe response labmda...")
                        showLoadingProgress = it
                    },
                    navigateToStartApp = { buttonNavigate ->
                        buttonClickNavigate = buttonNavigate
                        navigateToStartApp()
                    }
                )
            }



            TitleAccount()
            ImageAccount()
            DescriptionAccount()

            ButtonCloseSessionNextEnable(
                buttonCloseSessionAccountEnable = buttonCloseSessionAccountEnable,
                buttonClickNavigate = { buttonClickNavigate = it },
                buttonCloseSessionAccount = {
                    coroutineScope.launch {
                        authViewModel.logout()
                    }
                }
            )


        }
    }

}

@Composable
fun TitleAccount() {
    Spacer(modifier = Modifier.height(8.dp))
    Text(text = "Cerrar sesión", style = MaterialTheme.typography.headlineSmall)
}

@Composable
fun ImageAccount() {
    Spacer(modifier = Modifier.height(24.dp))
    Image(
        imageVector = ImageVector.vectorResource(id = R.drawable.auth_register_email),
        contentDescription = null,
        modifier = Modifier.size(180.dp)
    )
}

@Composable
fun DescriptionAccount() {
    Spacer(modifier = Modifier.height(8.dp))
    Text(text = "¡Te esperamos nuevamente!", style = MaterialTheme.typography.bodyLarge)
}

@Composable
fun ButtonCloseSessionNextEnable(
    buttonCloseSessionAccountEnable: Boolean,
    buttonClickNavigate: (Boolean) -> Unit,
    buttonCloseSessionAccount: () -> Unit
) {

    Spacer(modifier = Modifier.height(64.dp))

    Button(
        onClick = {
            buttonCloseSessionAccount()
            buttonClickNavigate(true)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = true,
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color(0xFFFF5E00),
            contentColor = Color(0XFFFFFFFF)
        )
    ) {
        Text(text = "Cerrar sesión", fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }

}

@Composable
fun ObserverResponseStatusAccountLogout(
    uiStateResponseAccount: StateNetwork<Boolean>,
    snackbarHostState: SnackbarHostState,
    showLoadingProgress: (Boolean) -> Unit,
    navigateToStartApp: (buttonNavigate: Boolean) -> Unit       
) {
    when (uiStateResponseAccount) {
        is StateNetwork.Loading -> {
            Log.i("dialog", "Cargando... Loading")
            showLoadingProgress(true)
        }

        is StateNetwork.Success -> {
            //showLoadingProgress(false)
            navigateToStartApp(false)
        }

        is StateNetwork.Error -> {
            val messageError = uiStateResponseAccount.message
            showLoadingProgress(false)

            LaunchedEffect(snackbarHostState) {
                val resultSnackbar = snackbarHostState.showSnackbar(
                    message = "$messageError",
                    actionLabel = "",
                    withDismissAction = true,
                    duration = SnackbarDuration.Indefinite
                )
                when (resultSnackbar) {
                    SnackbarResult.ActionPerformed -> {}

                    SnackbarResult.Dismissed -> {}
                }
            }
        }

        else -> {}

    }
}

@Composable
fun CircularProgressIndicatorAccountScreen(statusLoading: Boolean) {
    if (statusLoading) {

        /*Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(Modifier.align(Alignment.Center))
        }*/

        Log.i("dialog", "Cargando...")

        val preloaderLottieComposition by rememberLottieComposition(
            spec = LottieCompositionSpec.RawRes(
                R.raw.animation_loading
            )
        )
        val preloaderProgress by animateLottieCompositionAsState(
            composition = preloaderLottieComposition,
            iterations = LottieConstants.IterateForever,
            isPlaying = true
        )
        LottieAnimation(composition = preloaderLottieComposition, progress = { preloaderProgress })
    }
}
