package com.maggiver.conquistadorespentecostales.auth.ui

import android.content.Intent
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.firebase.auth.GoogleAuthProvider
import com.maggiver.conquistadorespentecostales.R
import com.maggiver.conquistadorespentecostales.appCore.valueObject.Constants
import com.maggiver.conquistadorespentecostales.appCore.valueObject.StateNetwork
import com.maggiver.conquistadorespentecostales.auth.presentation.AuthViewModel
import com.maggiver.conquistadorespentecostales.auth.presentation.ListErrorLoginUiState
import kotlinx.coroutines.launch


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 06,abril,2024
 * @COMPAN: Juice
 * @EMAIL: dmacevedo00@misena.edu.co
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

@Preview()
@Composable
fun LoginScreenScreenPreview() {
    LoginScreen({}, {}, {})
}

@Composable
fun LoginScreen(
    navigateToMasterApp: () -> Unit,
    navigateToRegister: () -> Unit,
    navigateToForgotePassword: () -> Unit
) {
    //Modifier.fillMaxSize().padding(dimensionResource(R.dimen.padding_medium))

    //vars locales
    val authViewModel: AuthViewModel = hiltViewModel<AuthViewModel>()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showLoadingProgress by remember { mutableStateOf(false) }
    val showDialogFullScreen by remember { mutableStateOf(false) }
    var buttonClickNavigate by remember { mutableStateOf(false) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current


    //observables e interaction user
    val emailLogin = authViewModel.emailLogin.observeAsState(initial = "")
    val passwordLogin by authViewModel.passwordLogin.observeAsState(initial = "")
    val buttonLoginNextEnable by authViewModel.buttonLoginNextEnable.collectAsStateWithLifecycle()


    //handleStatusUI
    val loginErrorsUiState by authViewModel.loginErrorsUiState.observeAsState(initial = ListErrorLoginUiState())


    //state response request network
    val uiStateResponseLogin =
        authViewModel.uiStateResponseRegister.collectAsStateWithLifecycle().value


    //mostrar cuadro de dialog con el listado de todas las cuentas que hayan iniciado sesion en ese telefono
    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        when (val account: GoogleSignInAccount? =
            authViewModel.handleSignInResult(task = GoogleSignIn.getSignedInAccountFromIntent(result.data))) {
            is GoogleSignInAccount -> {
                val credential = GoogleAuthProvider.getCredential(account.idToken, null)
                coroutineScope.launch {
                    authViewModel.signInWithGoogleCredential(credential)
                }
            }

            else -> {
                //mostrar errores
                var error = "No fue posible iniciar sesión con Google"
            }
        }
    }


    Scaffold(
        modifier = Modifier,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->


        Column {

            CircularProgressIndicatorLogin(statusLoading = showLoadingProgress)

            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxWidth()
                    .padding(0.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ImageLogin()
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                if (buttonClickNavigate) {
                    ObserverResponseStatusLogin(
                        uiStateResponseLogin = uiStateResponseLogin,
                        snackbarHostState = snackbarHostState,
                        showLoadingProgress = { showLoadingProgress = it },
                        navigateToMasterApp = { buttonNavigate ->
                            buttonClickNavigate = buttonNavigate
                            navigateToMasterApp()
                        }
                    )
                }

                //TitleLogin()

                //DescriptionLogin()

                EmailLogin(
                    emailLogin = emailLogin.value,
                    onTextFieldEmailLoginChange = { authViewModel.onTextFieldEmailLoginChange(it) },
                    focusManager = focusManager,
                    loginErrorsUiState = loginErrorsUiState,
                    clearEmailRegister = { authViewModel.clearEmailLogin() }
                )

                PasswordLogin(
                    passwordLogin = passwordLogin,
                    onTextFieldPasswordLoginChange = {
                        authViewModel.onTextFieldPasswordLoginChange(
                            it
                        )
                    },
                    keyboardController = keyboardController,
                    loginErrorsUiState = loginErrorsUiState,
                    clearPasswordLogin = { authViewModel.clearPasswordLogin() }
                )

                RecoverKey(navigateToForgotePassword = { navigateToForgotePassword() })

                ButtonLoginNextEnable(
                    buttonLoginNextEnable = buttonLoginNextEnable,
                    buttonClickNavigate = { buttonClickNavigate = it },
                    buttonLoginNext = {
                        coroutineScope.launch {
                            authViewModel.loginWithEmailAndPassword(emailLogin.value, passwordLogin)
                        }
                    }
                )

                GoToRegisterAccount(navigateToRegister = { navigateToRegister() })

                SignWithGoogle(
                    buttonClickNavigate = { buttonClickNavigate = it },
                    showDialogSignIn = {
                        signInWithGoogleLauncher(authViewModel.googleSignInClient, googleSignInLauncher)
                    }
                )

            }
        }
    }
}

@Composable
fun ImageLogin() {

    Image(
        painter = painterResource(id = R.drawable.titlecongreso),
        contentDescription = null,
        modifier = Modifier
            .fillMaxWidth(),
        contentScale = ContentScale.FillWidth
    )
}

@Composable
fun DescriptionLogin() {
    Spacer(modifier = Modifier.height(32.dp))
    Text(
        text = "Introduce tu email y contraseña para acceder a tu cuenta.",
        modifier = Modifier
            .fillMaxWidth(),
        textAlign = TextAlign.Justify,
        style = MaterialTheme.typography.bodyLarge
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailLogin(
    emailLogin: String,
    onTextFieldEmailLoginChange: (String) -> Unit,
    focusManager: FocusManager,
    loginErrorsUiState: ListErrorLoginUiState,
    clearEmailRegister: () -> Unit
) {
    var isFocusedEmailLogin by rememberSaveable { mutableStateOf(false) }
    val interactionSourceEmail = remember { MutableInteractionSource() }
    val visualTransformationEmail: VisualTransformation = VisualTransformation.None
    var isErrorValidationEmailLogin = false
    var validationField = false

    loginErrorsUiState.LoginUiState.forEach { item ->
        if (item.titleError == Constants.EMAIL_LOGIN) {
            isErrorValidationEmailLogin = item.showErrorFieldBorder
            validationField = item.validationStatusField
        }
    }

    Spacer(modifier = Modifier.height(20.dp))

    //input EmailRegister
    BasicTextField(
        value = emailLogin,
        onValueChange = {
            onTextFieldEmailLoginChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clickable { }
            .onFocusChanged {
                isFocusedEmailLogin = it.isFocused
            },
        enabled = true,
        readOnly = false,
        textStyle = TextStyle(
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            textDecoration = TextDecoration.None
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next
        ),
        keyboardActions = KeyboardActions(
            onNext = {
                focusManager.moveFocus(FocusDirection.Down)
            }
        ),
        singleLine = true,
        maxLines = 1,
        visualTransformation = visualTransformationEmail,
        interactionSource = interactionSourceEmail,
        cursorBrush = SolidColor(Color.Black)
    ) { innerTextField ->
        OutlinedTextFieldDefaults.DecorationBox(
            value = emailLogin,
            innerTextField = {
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationEmail,
            interactionSource = interactionSourceEmail,
            isError = if (isFocusedEmailLogin) {
                isErrorValidationEmailLogin
            } else {
                false
            },
            placeholder = {
                Text(
                    text = "Email",
                    modifier = Modifier.padding(start = 0.dp),
                    color = LocalContentColor.current.copy(alpha = 0.5f),
                    style = TextStyle(
                        fontStyle = FontStyle.Normal,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    ),
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Email,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp, end = 8.dp)
                        .size(32.dp),
                    tint = Color.Unspecified
                )
            },
            trailingIcon = {
                if (isFocusedEmailLogin && emailLogin.isNotEmpty()) {
                    IconButton(
                        onClick = { clearEmailRegister() },
                        modifier = Modifier.size(64.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Cancel,
                            contentDescription = null,
                            modifier = Modifier
                                .padding(all = 8.dp)
                                .size(48.dp),
                            tint = Color.Unspecified
                        )
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Black,
            ),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp),
            // update border thickness and shape
            container = {
                OutlinedTextFieldDefaults.Container(
                    enabled = true,
                    isError = if (isFocusedEmailLogin) {
                        isErrorValidationEmailLogin
                    } else {
                        false
                    },
                    interactionSource = interactionSourceEmail,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF000000),
                        unfocusedBorderColor = Color(0xFF313131),
                        focusedContainerColor = Color(0xFFF8F8F8),
                        unfocusedContainerColor = Color(0xFFF2F2F2),
                        errorBorderColor = Color(0xFFB00020),
                        errorContainerColor = Color(0xFFE6E6E6)
                    ),
                    shape = RoundedCornerShape(8.dp), //OutlinedTextFieldDefaults.shape
                    focusedBorderThickness = 3.dp,
                    unfocusedBorderThickness = 1.dp
                )
            }
        )
    }//END email login

    if (!validationField && isFocusedEmailLogin && isErrorValidationEmailLogin) {
        Column {
            loginErrorsUiState.LoginUiState[0].listErrorsRegisterUiState.forEach { item ->
                Text(
                    text = item,
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .fillMaxWidth(),
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Start
                )
            }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordLogin(
    passwordLogin: String,
    onTextFieldPasswordLoginChange: (String) -> Unit,
    keyboardController: SoftwareKeyboardController?,
    loginErrorsUiState: ListErrorLoginUiState,
    clearPasswordLogin: () -> Unit
) {

    var isFocusedPasswordLogin by rememberSaveable { mutableStateOf(false) }
    val interactionSourcePassword = remember { MutableInteractionSource() }
    var passwordVisibility by remember { mutableStateOf(false) }
    val visualTransformationPassword: VisualTransformation =
        if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation()
    var isErrorValidationPasswordLogin = false
    var validationField = false


    loginErrorsUiState.LoginUiState.forEach { item ->
        if (item.titleError == Constants.PASSWORD_LOGIN) {
            isErrorValidationPasswordLogin = item.showErrorFieldBorder
            validationField = item.validationStatusField
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    //input password login
    BasicTextField(
        value = passwordLogin,
        onValueChange = {
            onTextFieldPasswordLoginChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clickable { }
            .onFocusChanged {
                isFocusedPasswordLogin = it.isFocused
            },
        enabled = true,
        readOnly = false,
        textStyle = TextStyle(
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            textDecoration = TextDecoration.None
        ),
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.None,
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(
            onDone = {
                keyboardController!!.hide()
            }
        ),
        singleLine = true,
        maxLines = 1,
        visualTransformation = visualTransformationPassword,
        interactionSource = interactionSourcePassword,
        cursorBrush = SolidColor(Color.Black)
    ) { innerTextField ->
        OutlinedTextFieldDefaults.DecorationBox(
            value = passwordLogin,
            innerTextField = {
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationPassword,
            interactionSource = interactionSourcePassword,
            isError = if (isFocusedPasswordLogin) {
                isErrorValidationPasswordLogin
            } else {
                false
            },
            placeholder = {
                Text(
                    text = "Clave",
                    modifier = Modifier.padding(start = 0.dp),
                    color = LocalContentColor.current.copy(alpha = 0.5f),
                    style = TextStyle(
                        fontStyle = FontStyle.Normal,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        textDecoration = TextDecoration.None
                    ),
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Lock,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp, end = 8.dp)
                        .size(32.dp),
                    tint = Color(0xFFFF5E00)
                )
            },
            trailingIcon = {

                if (isFocusedPasswordLogin && passwordLogin.isNotEmpty()) {
                    IconButton(
                        onClick = { passwordVisibility = !passwordVisibility },
                        modifier = Modifier.size(25.dp)
                    ) {
                        Icon(
                            imageVector = if (passwordVisibility) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null,
                            tint = if (isFocusedPasswordLogin) {
                                Color(0xFF585858)
                            } else {
                                //LocalContentColor.current.copy(alpha = 0.7f)
                                Color(0XFF7F4E1D)
                            },
                        )
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Black,
            ),
            contentPadding = PaddingValues(start = 16.dp),
            // update border thickness and shape
            container = {
                OutlinedTextFieldDefaults.Container(
                    enabled = true,
                    isError = if (isFocusedPasswordLogin) {
                        isErrorValidationPasswordLogin
                    } else {
                        false
                    },
                    interactionSource = interactionSourcePassword,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF000000),
                        unfocusedBorderColor = Color(0xFF313131),
                        focusedContainerColor = Color(0xFFF8F8F8),
                        unfocusedContainerColor = Color(0xFFF2F2F2),
                        errorBorderColor = Color(0xFFB00020),
                        errorContainerColor = Color(0xFFE6E6E6)
                    ),
                    shape = RoundedCornerShape(8.dp), //OutlinedTextFieldDefaults.shape
                    focusedBorderThickness = 3.dp,
                    unfocusedBorderThickness = 1.dp
                )
            }
        )
    }//END input password login

    if (!validationField && isFocusedPasswordLogin && isErrorValidationPasswordLogin) {
        Column {
            loginErrorsUiState.LoginUiState[1].listErrorsRegisterUiState.forEach { item ->
                Text(
                    text = item,
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .fillMaxWidth(),
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}

@Composable
fun RecoverKey(navigateToForgotePassword: () -> Unit) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(
        text = "Has olvidado tu contraseña",
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navigateToForgotePassword() },
        color = Color(0XFFFF5E00),
        textDecoration = TextDecoration.Underline,
        textAlign = TextAlign.End,
        style = MaterialTheme.typography.bodyMedium,

        )
}

@Composable
fun ButtonLoginNextEnable(
    buttonLoginNextEnable: Boolean,
    buttonClickNavigate: (Boolean) -> Unit,
    buttonLoginNext: () -> Unit
) {

    Spacer(modifier = Modifier.height(32.dp))

    Button(
        onClick = {
            buttonLoginNext()
            buttonClickNavigate(true)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = buttonLoginNextEnable,
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color(0xFFFF0000),
            contentColor = Color(0XFFFFFFFF)
        )
    ) {
        Text(text = "Ingresar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun GoToRegisterAccount(navigateToRegister: () -> Unit) {

    Spacer(modifier = Modifier.height(32.dp))

    Row(
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "¿No tienes una cuenta?,",
            modifier = Modifier,
            color = Color(0xFF000000),
            textAlign = TextAlign.End,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "Registrarse",
            modifier = Modifier
                .padding(start = 8.dp)
                .clickable { navigateToRegister() },
            color = Color(0XFFFF5E00),
            textDecoration = TextDecoration.Underline,
            textAlign = TextAlign.End,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun ObserverResponseStatusLogin(
    uiStateResponseLogin: StateNetwork<Boolean>,
    snackbarHostState: SnackbarHostState,
    showLoadingProgress: (Boolean) -> Unit,
    navigateToMasterApp: (buttonNavigate: Boolean) -> Unit,
) {

    when (uiStateResponseLogin) {

        is StateNetwork.Loading -> {
            Log.i("authgoogle", "Loading... google")
            showLoadingProgress(true)
        }

        is StateNetwork.Success -> {

            if (uiStateResponseLogin.data) {
                navigateToMasterApp(false)
            } else {

                showLoadingProgress(false)
                val messageError = "No fue posible iniciar sesión con Google"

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

        }

        is StateNetwork.Error -> {
            val messageError = uiStateResponseLogin.message
            //Toast.makeText(context, messageError, Toast.LENGTH_LONG).show()
            Log.d("auth", "error: ${uiStateResponseLogin.message}")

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
fun CircularProgressIndicatorLogin(statusLoading: Boolean) {
    if (statusLoading) {

        /*Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(Modifier.align(Alignment.Center))
        }*/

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

@Composable
fun SignWithGoogle(
    buttonClickNavigate: (Boolean) -> Unit,
    showDialogSignIn: () -> Unit
) {

    Spacer(modifier = Modifier.height(32.dp))

    Button(
        onClick = {
            buttonClickNavigate(true)
            showDialogSignIn()
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = true,
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color(0xFF425410),
            contentColor = Color(0XFFFFFFFF)
        )
    ) {
        Image(
            imageVector = ImageVector.vectorResource(id = R.drawable.google_icon),
            contentDescription = null
        )
        Text(
            text = "Iniciar sesión con Google",
            modifier = Modifier.padding(start = 8.dp),
            color = Color(0XFFFFFFFF),
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal
        )
    }


}

fun signInWithGoogleLauncher(
    googleSignInClient: GoogleSignInClient,
    googleSignInLauncher: ManagedActivityResultLauncher<Intent, ActivityResult>,
) {
    val signInIntent = googleSignInClient.signInIntent
    googleSignInLauncher.launch(signInIntent)
}