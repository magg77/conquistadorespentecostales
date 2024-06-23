package com.maggiver.conquistadorespentecostales.auth.ui

import android.content.Intent
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.SystemSecurityUpdateGood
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
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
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
import com.maggiver.conquistadorespentecostales.auth.presentation.ListErrorRegisterEmailUiState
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

@Composable
fun RegisterEmailScreen(
    navigateToLogin: () -> Unit,
    navigateToValidateEmail: (emailRegister: String) -> Unit,
    lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current,
    navigateToMasterApp: () -> Unit
) {

    /*val currentOnStart by rememberUpdatedState(onStart)
    val currentOnStop by rememberUpdatedState(onStop)*/

    /*val lifecycleOwner2 = LocalLifecycleOwner.current
    val lifecycleState by lifecycleOwner2.lifecycle.currentStateFlow.collectAsState()
    LaunchedEffect(lifecycleState) {
        // Do something with your state
        // You may want to use DisposableEffect or other alternatives
        // instead of LaunchedEffect
        when (lifecycleState) {
            Lifecycle.State.DESTROYED -> {}
            Lifecycle.State.INITIALIZED -> {}
            Lifecycle.State.CREATED -> {}
            Lifecycle.State.STARTED -> {}
            Lifecycle.State.RESUMED -> {

            }
        }
    }*/

    //vars locales
    val authViewModel: AuthViewModel = hiltViewModel<AuthViewModel>()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showLoadingProgress by remember { mutableStateOf(false) }
    var buttonClickNavigate by remember { mutableStateOf(false) }

    val contextLocal = LocalContext.current
    val localConfiguration = LocalConfiguration.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current


    //observables e interaction user
    val emailRegister = authViewModel.emailRegister.observeAsState(initial = "")
    val passwordRegister by authViewModel.passwordRegister.observeAsState(initial = "")
    val passwordRegisterConfirm = authViewModel.passwordRegisterConfirm.observeAsState(initial = "")
    val buttonRegisterEmailNextEnable =
        authViewModel.buttonRegisterEmailNextEnable.collectAsStateWithLifecycle()


    //handleStatusUI
    val registerEmailErrorsUiState =
        authViewModel.registerEmailErrorsUiState.observeAsState(initial = ListErrorRegisterEmailUiState())


    //state response request network
    val uiStateResponseRegister =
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
            }
        }
    }


    /*DisposableEffect(lifecycleOwner) {
        // Create an observer that triggers our remembered callbacks
        // for sending analytics events

        val observer = LifecycleEventObserver { source, event ->
            if (event == Lifecycle.Event.ON_START) {
                Log.i("life", "event: ON_START")
            } else if (event == Lifecycle.Event.ON_RESUME) {
                Log.i("life", "event: ON_RESUME")
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                Log.i("life", "event: ON_PAUSE")
            } else if (event == Lifecycle.Event.ON_STOP) {
                Log.i("life", "event: ON_STOP")
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                Log.i("life", "event: ON_DESTROY")

                /*coroutineScope.launch {
                    authViewModel.onDestroyEvent()
                }
                destroyEventRegister = true*/

            }
        }


        // Add the observer to the lifecycle
        lifecycleOwner.lifecycle.addObserver(observer)

        // When the effect leaves the Composition, remove the observer
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }*/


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
                ObserverResponseStatusRegisterEmail(
                    uiStateResponseRegisterEmailAndPassword = uiStateResponseRegister,
                    snackbarHostState = snackbarHostState,
                    showLoadingProgress = { showLoadingProgress = it },
                    navigateToValidateEmail = { buttonNavigate ->
                        buttonClickNavigate = buttonNavigate
                        navigateToValidateEmail(emailRegister.value)
                    },
                    navigateToMasterApp = { buttonNavigate ->
                        buttonClickNavigate = buttonNavigate
                        navigateToMasterApp()
                    }
                )
            }

            CircularProgressIndicatorRegister(showLoadingProgress)

            TitleRegister()
            IndicatorProgressRegister()
            ImageRegister()

            EmailRegister(
                emailRegister = emailRegister,
                onTextFieldEmailRegisterChange = { authViewModel.onTextFieldEmailRegisterChange(it) },
                focusManager = focusManager,
                registerEmailErrorsUiState = registerEmailErrorsUiState.value,
                clearEmailRegister = { authViewModel.clearEmailRegister() }
            )

            PasswordRegister(
                passwordRegister = passwordRegister,
                onTextFieldPasswordRegisterChange = {
                    authViewModel.onTextFieldPasswordRegisterChange(
                        it
                    )
                },
                focusManager = focusManager,
                registerEmailErrorsUiState = registerEmailErrorsUiState.value,
                clearPasswordRegister = { authViewModel.clearPasswordRegister() }
            )

            ConfirmPasswordRegisterRegister(
                passwordRegisterConfirm = passwordRegisterConfirm.value,
                onTextFieldconfirmPasswordRegisterChange = {
                    authViewModel.onTextFieldconfirmPasswordRegisterChange(
                        it
                    )
                },
                keyboardController = keyboardController,
                registerEmailErrorsUiState = registerEmailErrorsUiState.value,
                clearLastconfirmPasswordRegister = { authViewModel.clearConfirmPasswordRegister() }
            )

            //DescriptionRegister()

            ButtonRegisterEmailNextEnable(
                buttonRegisterEmailNextEnable = buttonRegisterEmailNextEnable,
                buttonClickNavigate = { buttonClickNavigate = it },
                buttonRegisterEmailNext = {
                    coroutineScope.launch {
                        authViewModel.createAccountWithEmailAndPasswordFirebaseAuth(
                            emailRegister.value,
                            passwordRegister
                        )
                    }
                }
            )

            GoToLoginAccount(navigateToLogin = { navigateToLogin() })


            SignWithGoogleRegister(
                buttonClickNavigate = { buttonClickNavigate = it },
                showDialogSignIn = {
                    signInWithGoogleLauncher(authViewModel.googleSignInClient, googleSignInLauncher)
                }
            )

        }
    }
}

@Composable
fun TitleRegister() {
    Spacer(modifier = Modifier.height(8.dp))
    Text(text = "Crear cuenta", style = MaterialTheme.typography.headlineSmall)
}

@Composable
fun IndicatorProgressRegister() {
    Spacer(modifier = Modifier.height(24.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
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
fun ImageRegister() {

    Spacer(modifier = Modifier.height(32.dp))

    Image(
        imageVector = ImageVector.vectorResource(id = R.drawable.auth_register_email),
        contentDescription = null,
        modifier = Modifier
            .size(130.dp)
        //.border(1.dp, Color.Black, RectangleShape)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailRegister(
    emailRegister: State<String>,
    onTextFieldEmailRegisterChange: (String) -> Unit,
    focusManager: FocusManager,
    registerEmailErrorsUiState: ListErrorRegisterEmailUiState,
    clearEmailRegister: () -> Unit,
) {
    var isFocusedEmailRegister by rememberSaveable { mutableStateOf(false) }
    val interactionSourceEmail = remember { MutableInteractionSource() }
    val visualTransformationEmail: VisualTransformation = VisualTransformation.None
    var isErrorValidationEmailRegister = false
    var validationField = false

    registerEmailErrorsUiState.RegisterUiState.forEach { item ->
        if (item.titleError == Constants.EMAIL_REGISTER) {
            isErrorValidationEmailRegister = item.showErrorFieldBorder
            validationField = item.validationStatusField
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    //input EmailRegister
    BasicTextField(
        value = emailRegister.value,
        onValueChange = {
            onTextFieldEmailRegisterChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clickable { }
            .onFocusChanged {
                isFocusedEmailRegister = it.isFocused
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
            value = emailRegister.value,
            innerTextField = {
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationEmail,
            interactionSource = interactionSourceEmail,
            isError = if (isFocusedEmailRegister) {
                isErrorValidationEmailRegister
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
                if (isFocusedEmailRegister && emailRegister.value.isNotEmpty()) {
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
                    isError = if (isFocusedEmailRegister) {
                        isErrorValidationEmailRegister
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
    }//END email register

    if (!validationField && isFocusedEmailRegister && isErrorValidationEmailRegister) {
        Column {
            registerEmailErrorsUiState.RegisterUiState[0].listErrorsRegisterUiState.forEach { item ->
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
fun PasswordRegister(
    passwordRegister: String,
    onTextFieldPasswordRegisterChange: (String) -> Unit,
    focusManager: FocusManager,
    registerEmailErrorsUiState: ListErrorRegisterEmailUiState,
    clearPasswordRegister: () -> Unit,
) {

    var isFocusedPasswordRegister by rememberSaveable { mutableStateOf(false) }
    val interactionSourcePassword = remember { MutableInteractionSource() }
    var passwordVisibility by remember { mutableStateOf(false) }
    val visualTransformationPassword: VisualTransformation =
        if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation()
    var isErrorValidationPasswordRegister = false
    var validationField = false


    registerEmailErrorsUiState.RegisterUiState.forEach { item ->
        if (item.titleError == Constants.PASSWORD_REGISTER) {
            isErrorValidationPasswordRegister = item.showErrorFieldBorder
            validationField = item.validationStatusField
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    //input passwordRegister
    BasicTextField(
        value = passwordRegister,
        onValueChange = {
            onTextFieldPasswordRegisterChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clickable { }
            .onFocusChanged {
                isFocusedPasswordRegister = it.isFocused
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
            imeAction = ImeAction.Next
        ),
        keyboardActions = KeyboardActions(
            onNext = {
                focusManager.moveFocus(FocusDirection.Down)
            }
        ),
        singleLine = true,
        maxLines = 1,
        visualTransformation = visualTransformationPassword,
        interactionSource = interactionSourcePassword,
        cursorBrush = SolidColor(Color.Black)
    ) { innerTextField ->
        OutlinedTextFieldDefaults.DecorationBox(
            value = passwordRegister,
            innerTextField = {
                /* Box(modifier = Modifier) {
                     if (nameRegister.isEmpty()) {
                         Text(
                             text = "Tu Email",
                             color = LocalContentColor.current.copy(alpha = 0.6f)
                         )
                     }
                 }*/
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationPassword,
            interactionSource = interactionSourcePassword,
            isError = if (isFocusedPasswordRegister) {
                isErrorValidationPasswordRegister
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
                    imageVector = Icons.Outlined.Security,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp, end = 8.dp)
                        .size(32.dp),
                    tint = Color.Unspecified
                )
            },
            trailingIcon = {
                if (isFocusedPasswordRegister && passwordRegister.isNotEmpty()) {
                    IconButton(
                        onClick = { passwordVisibility = !passwordVisibility },
                        modifier = Modifier.size(25.dp)
                    ) {
                        Icon(
                            imageVector = if (passwordVisibility) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null,
                            tint = if (isFocusedPasswordRegister) {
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
                    isError = if (isFocusedPasswordRegister) {
                        isErrorValidationPasswordRegister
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
    }//END password register

    if (!validationField && isFocusedPasswordRegister && isErrorValidationPasswordRegister) {
        Column {
            registerEmailErrorsUiState.RegisterUiState[1].listErrorsRegisterUiState.forEach { item ->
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
fun ConfirmPasswordRegisterRegister(
    passwordRegisterConfirm: String,
    onTextFieldconfirmPasswordRegisterChange: (String) -> Unit,
    keyboardController: SoftwareKeyboardController?,
    registerEmailErrorsUiState: ListErrorRegisterEmailUiState,
    clearLastconfirmPasswordRegister: () -> Unit
) {
    var isFocusedPasswordRegisterConfirm by rememberSaveable { mutableStateOf(false) }
    val interactionSourceLastPassword = remember { MutableInteractionSource() }
    var passwordVisibility by remember { mutableStateOf(false) }
    val visualTransformationPassword: VisualTransformation =
        if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation()

    var isErrorValidationPasswordRegister = false
    var validationField = false


    registerEmailErrorsUiState.RegisterUiState.forEach { item ->
        if (item.titleError == Constants.PASSWORD_REGISTER_CONFIRM) {
            isErrorValidationPasswordRegister = item.showErrorFieldBorder
            validationField = item.validationStatusField
        }
    }

    Spacer(modifier = Modifier.height(16.dp))
    //input confirm password register
    BasicTextField(
        value = passwordRegisterConfirm,
        onValueChange = {
            onTextFieldconfirmPasswordRegisterChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clickable { }
            .onFocusChanged {
                isFocusedPasswordRegisterConfirm = it.isFocused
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
        interactionSource = interactionSourceLastPassword,
        cursorBrush = SolidColor(Color.Black)
    ) { innerTextField ->
        OutlinedTextFieldDefaults.DecorationBox(
            value = passwordRegisterConfirm,
            innerTextField = {
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationPassword,
            interactionSource = interactionSourceLastPassword,
            isError = if (isFocusedPasswordRegisterConfirm) {
                isErrorValidationPasswordRegister
            } else {
                false
            },
            placeholder = {
                Text(
                    text = "Cofirmar tu clave",
                    modifier = Modifier.padding(start = 0.dp),
                    color = LocalContentColor.current.copy(alpha = 0.5f),
                    style = TextStyle(
                        fontStyle = FontStyle.Normal,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.SystemSecurityUpdateGood,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp, end = 8.dp)
                        .size(32.dp),
                    tint = Color.Unspecified
                )
            },
            trailingIcon = {
                if (isFocusedPasswordRegisterConfirm && passwordRegisterConfirm.isNotEmpty()) {
                    IconButton(
                        onClick = { passwordVisibility = !passwordVisibility },
                        modifier = Modifier.size(25.dp)
                    ) {
                        Icon(
                            imageVector = if (passwordVisibility) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null,
                            tint = if (isFocusedPasswordRegisterConfirm) {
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
                    isError = if (isFocusedPasswordRegisterConfirm) {
                        isErrorValidationPasswordRegister
                    } else {
                        false
                    },
                    interactionSource = interactionSourceLastPassword,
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
    }//END confirm password register

    if (!validationField && isFocusedPasswordRegisterConfirm && isErrorValidationPasswordRegister) {
        Column {
            registerEmailErrorsUiState.RegisterUiState[2].listErrorsRegisterUiState.forEach { item ->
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
fun RegisterEmailDescription() {
    Spacer(modifier = Modifier.height(32.dp))
    Text(
        text = "Necesitamos verificar tu Email. Le enviaremos un correo de verificación, revisalo.",
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Start,
        style = MaterialTheme.typography.bodyLarge
    )
}

@Composable
fun ButtonRegisterEmailNextEnable(
    buttonRegisterEmailNextEnable: State<Boolean>,
    buttonClickNavigate: (Boolean) -> Unit,
    buttonRegisterEmailNext: () -> Unit
) {

    Spacer(modifier = Modifier.height(32.dp))

    Button(
        onClick = {
            buttonRegisterEmailNext()
            buttonClickNavigate(true)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = buttonRegisterEmailNextEnable.value,
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color(0xFFFF5E00),
            contentColor = Color(0XFFFFFFFF)
        )
    ) {
        Text(text = "Siguiente", fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun GoToLoginAccount(
    navigateToLogin: () -> Unit
) {
    Spacer(modifier = Modifier.height(32.dp))
    Row(
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "¿Ya tienes una cuenta?,",
            modifier = Modifier,
            color = Color(0xFF000000),
            textAlign = TextAlign.End,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "Acceso",
            modifier = Modifier
                .padding(start = 8.dp)
                .clickable { navigateToLogin() },
            color = Color(0XFFFF5E00),
            textDecoration = TextDecoration.Underline,
            textAlign = TextAlign.End,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun ObserverResponseStatusRegisterEmail(
    uiStateResponseRegisterEmailAndPassword: StateNetwork<Boolean>,
    snackbarHostState: SnackbarHostState,
    showLoadingProgress: (Boolean) -> Unit,
    navigateToMasterApp: (buttonNavigate: Boolean) -> Unit,
    navigateToValidateEmail: (buttonNavigate: Boolean) -> Unit,
) {

    when (uiStateResponseRegisterEmailAndPassword) {

        is StateNetwork.Loading -> {
            showLoadingProgress(true)
        }

        is StateNetwork.Success -> {

            if (uiStateResponseRegisterEmailAndPassword.data) {

                if (Constants.USER_LOCAL.providerTypeLogin.equals(Constants.GOOGLE_AUTH)) {
                    navigateToMasterApp(false)
                } else {
                    navigateToValidateEmail(false)
                }

            } else {

                showLoadingProgress(false)
                val messageError = "No fue posible inicar con Google"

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
            val messageError = uiStateResponseRegisterEmailAndPassword.message
            //Toast.makeText(context, messageError, Toast.LENGTH_LONG).show()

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
fun CircularProgressIndicatorRegister(statusLoading: Boolean) {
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
fun SignWithGoogleRegister(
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
            text = "Registrarse con Google",
            modifier = Modifier.padding(start = 8.dp),
            color = Color(0XFFFFFFFF),
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal
        )
    }


}

fun signInWithGoogleLauncherRegister(
    googleSignInClient: GoogleSignInClient,
    googleSignInLauncher: ManagedActivityResultLauncher<Intent, ActivityResult>,
) {
    val signInIntent = googleSignInClient.signInIntent
    googleSignInLauncher.launch(signInIntent)
}