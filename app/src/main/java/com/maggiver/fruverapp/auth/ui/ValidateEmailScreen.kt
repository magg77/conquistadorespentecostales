package com.maggiver.fruverapp.auth.ui

import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.maggiver.fruverapp.R
import com.maggiver.fruverapp.appCore.navigation.routes.RoutesAuth
import com.maggiver.fruverapp.appCore.valueObject.StateNetwork
import com.maggiver.fruverapp.auth.presentation.AuthViewModel


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 28,mayo,2024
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
fun ValidateEmailScreen(
    navController: NavController,
    emailRegister: String,
    navigateToDataPersonalScreen: () -> Unit
) {

    //vars locales
    val authViewModel: AuthViewModel = hiltViewModel<AuthViewModel>()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showLoadingProgress by remember { mutableStateOf(false) }
    var showDialogFullScreen by remember { mutableStateOf(false) }
    var buttonClickNavigate by remember { mutableStateOf(false) }


    //observables e interaction user
    val buttonValidateEmailNextEnable =
        authViewModel.buttonValidateEmailNextEnable.observeAsState(false)


    //state response request network
    val uiStateResponseRegister =
        authViewModel.uiStateResponseRegister.collectAsState().value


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

            if (buttonClickNavigate) {
                ObserverResponseStatusValidateEmail(
                    uiStateResponseRegister = uiStateResponseRegister,
                    snackbarHostState = snackbarHostState,
                    showLoadingProgress = { showLoadingProgress = it },
                    buttonClickNavigate = {
                        buttonClickNavigate = false
                    }
                )
            }

            BackHandler(
                onBack = {
                    if (navController.previousBackStackEntry?.destination?.route == RoutesAuth.RegisterRoute.route) {
                        //Log.i("back", "ruta anterior: ${navController.currentBackStack}")
                        //navController.popBackStack(RoutesAuth.StartRouteAuth.route, inclusive = false)

                        showDialogFullScreen = true
                        Log.i("back", "Siiiiiiii   ruta anterior ValidateEmailScreen: ${navController.previousBackStackEntry?.destination?.route}")

                    }
                }
            )

            DialogConfirmEmailRegister(
                showDialogFullScreen = showDialogFullScreen,
                onConfirmation = {

                    //eliminar correo de authentication firebase

                    showDialogFullScreen = it
                    navController.popBackStack(
                        route = "${RoutesAuth.ValidateEmailRoute.route}/{emailRegister}",
                        inclusive = true,
                        saveState = false
                    )
                },
                dismissButton = {
                    showDialogFullScreen = it
                }
            )

            TitleValidateEmailRegister()
            IndicatorProgressValidateEmailRegister()
            //ImageValidateEmailRegister()
            DescriptionValidateEmail(
                emailRegister = emailRegister,
                buttonValidateEmailNextEnable = buttonValidateEmailNextEnable.value
            )
            ButtonValidateEmailNextEnable(
                buttonValidateEmailNextEnable = buttonValidateEmailNextEnable.value,
                navigateToDataPersonalScreen = { navigateToDataPersonalScreen() }
            )

            /*FIXME: pendiente validar cuantas veces se ejecuta este request */
            LaunchedEffect(Unit) {
                navigateToValidateEmailFirebaseAuth(authViewModel = authViewModel)
            }

        }
    }
}


@Composable
fun TitleValidateEmailRegister() {
    Spacer(modifier = Modifier.height(8.dp))
    Text(text = "Crear cuenta", style = MaterialTheme.typography.headlineSmall)
}

@Composable
fun IndicatorProgressValidateEmailRegister() {

    Spacer(modifier = Modifier.height(24.dp))

    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .padding(start = 4.dp, end = 4.dp)
                .width(50.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF3F3F3))
                .border(1.dp, Color(0XFFA4A4A4), RoundedCornerShape(8.dp))
        )
        Box(
            modifier = Modifier
                .padding(start = 4.dp, end = 4.dp)
                .width(80.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFF5E00))
                .border(1.dp, Color.Unspecified, RoundedCornerShape(8.dp))
        )
        Box(
            modifier = Modifier
                .padding(start = 4.dp, end = 4.dp)
                .width(50.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF3F3F3))
                .border(1.dp, Color(0XFFA4A4A4), RoundedCornerShape(8.dp))
        )
    }
}

@Composable
fun DescriptionValidateEmail(emailRegister: String, buttonValidateEmailNextEnable: Boolean) {

    Spacer(modifier = Modifier.height(64.dp))

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, Color(0XFFFF5E00), RoundedCornerShape(24.dp))
            .background(Color(0xFFF3F3F3))
            .padding(vertical = 0.dp, horizontal = 24.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(48.dp))

            ImageValidateEmailRegister(buttonValidateEmailNextEnable = buttonValidateEmailNextEnable)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Necesitamos validar tu Email.",
                fontSize = 24.sp,
                lineHeight = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Justify
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Se ha enviado un correo de validación a la siguiente dirección:",
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Start
            )
            Text(
                text = emailRegister,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start
            )

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun ImageValidateEmailRegister(buttonValidateEmailNextEnable: Boolean) {

    if (buttonValidateEmailNextEnable) {
        Image(
            painter = painterResource(id = R.drawable.lista_de_verificacion),
            contentDescription = "Email check",
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        )
    } else {
        val preloaderLottieComposition by rememberLottieComposition(
            spec = LottieCompositionSpec.RawRes(
                R.raw.validate3
            )
        )
        val preloaderProgress by animateLottieCompositionAsState(
            composition = preloaderLottieComposition,
            iterations = LottieConstants.IterateForever,
            isPlaying = true
        )
        LottieAnimation(
            composition = preloaderLottieComposition,
            progress = { preloaderProgress },
            modifier = Modifier.size(100.dp)
        )
    }
}

@Composable
fun ButtonValidateEmailNextEnable(
    buttonValidateEmailNextEnable: Boolean,
    navigateToDataPersonalScreen: () -> Unit
) {

    Spacer(modifier = Modifier.height(64.dp))

    Button(
        onClick = { navigateToDataPersonalScreen() },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = buttonValidateEmailNextEnable,
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color(0xFFFF5E00),
            contentColor = Color(0XFFFFFFFF)
        )
    ) {
        Text(text = "Siguiente", fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun DialogConfirmEmailRegister(
    showDialogFullScreen: Boolean,
    onConfirmation: (Boolean) -> Unit,
    dismissButton: (Boolean) -> Unit,
) {
    if (showDialogFullScreen) {
        Dialog(
            onDismissRequest = {
                showDialogFullScreen
            }
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0XFFFFFFFF),
                ),
                shape = RoundedCornerShape(16.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Cancelar Registro",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp),
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Esta acción provocará que pierdas tu avance. ¿Deseas salir?",
                        fontSize = 18.sp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Image(
                        painter = painterResource(id = R.drawable.warn_dialog),
                        contentDescription = "imageDescription",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .height(160.dp)
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .background(Color(0XFFFFEAEA)),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Button(
                            onClick = { dismissButton(false) },
                            modifier = Modifier
                                .height(48.dp)
                                .padding(start = 20.dp, end = 20.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = Color(0XFFFFEAEA),
                                contentColor = Color(0xFF000000)
                            ),
                            border = BorderStroke(1.dp, SolidColor(Color(0xFFFF5E00)))
                        ) {
                            Text(text = "Cancelar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = { onConfirmation(false) },
                            modifier = Modifier
                                .height(48.dp)
                                .padding(start = 20.dp, end = 20.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = Color(0XFFFF5E00),
                                contentColor = Color(0xFFFFFFFF)
                            )
                        ) {
                            Text(text = "Aceptar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }

                    }
                }
            }
        }
    }

}


suspend fun navigateToValidateEmailFirebaseAuth(
    authViewModel: AuthViewModel
) {
    authViewModel.validateEmailFirebaseAuth()
}

@Composable
fun ObserverResponseStatusValidateEmail(
    uiStateResponseRegister: StateNetwork<Boolean>,
    snackbarHostState: SnackbarHostState,
    showLoadingProgress: (Boolean) -> Unit,
    buttonClickNavigate: () -> Unit
) {

    when (uiStateResponseRegister) {

        is StateNetwork.Loading -> {
            showLoadingProgress(true)
        }

        is StateNetwork.Success -> {
            buttonClickNavigate()
        }

        is StateNetwork.Error -> {
            val messageError = uiStateResponseRegister.message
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