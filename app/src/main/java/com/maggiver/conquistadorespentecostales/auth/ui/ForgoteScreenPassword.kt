package com.maggiver.conquistadorespentecostales.auth.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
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
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.maggiver.conquistadorespentecostales.R
import com.maggiver.conquistadorespentecostales.appCore.valueObject.Constants
import com.maggiver.conquistadorespentecostales.appCore.valueObject.StateNetwork
import com.maggiver.conquistadorespentecostales.auth.presentation.AuthViewModel
import com.maggiver.conquistadorespentecostales.auth.presentation.ListErrorRecoveryPasswordUiState
import kotlinx.coroutines.launch


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 08,abril,2024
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
fun ForgotePasswordScreen(
    navigateToLogin: () -> Unit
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
    val emailRecoveryPassword = authViewModel.emailRecoveryPassword.observeAsState("")
    val buttonRecoveryPasswordNextEnable by authViewModel.buttonRecoveryPasswordNextEnable.collectAsStateWithLifecycle()

    //handleStatusUI
    val recoveryPasswordErrorsUiState by
    authViewModel.recoveryPasswordErrorsUiState.observeAsState(initial = ListErrorRecoveryPasswordUiState())

    //state response request network
    val uiStateResponseRecoveryPassoword =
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

            if (buttonClickNavigate) {
                ObserverResponseStatusRecovery(
                    uiStateResponseLogin = uiStateResponseRecoveryPassoword,
                    snackbarHostState = snackbarHostState,
                    showLoadingProgress = { showLoadingProgress = it },
                    navigateToLogin = { buttonNavigate ->
                        buttonClickNavigate = buttonNavigate
                        navigateToLogin()
                    }
                )
            }

            CircularProgressIndicatorRecovery(statusLoading = showLoadingProgress)

            TitleRecoverPassword()
            ImageRecoverPassword()
            DescriptionRecoverPassword()

            EmailRecoveryPassword(
                emailRecoveryPassword = emailRecoveryPassword.value,
                onTextFieldEmailRecoveryChange = { authViewModel.onTextFieldEmailRecoveryChange(it) },
                keyboardController = keyboardController,
                recoveryPasswordErrorsUiState = recoveryPasswordErrorsUiState,
                clearEmailRecovery = { authViewModel.clearEmailRecovery() }
            )

            ButtonRecoveryPasswordNextEnable(
                buttonLoginNextEnable = buttonRecoveryPasswordNextEnable,
                buttonClickNavigate = { buttonClickNavigate = it },
                buttonLoginNext = {
                    coroutineScope.launch {
                        authViewModel.recoveryPassword(emailRecoveryPassword.value)
                    }
                }
            )

        }
    }


}

@Composable
fun TitleRecoverPassword() {

    Spacer(modifier = Modifier.height(8.dp))
    Text(text = "Recuperar tu password", style = MaterialTheme.typography.headlineSmall)
}

@Composable
fun ImageRecoverPassword() {
    Spacer(modifier = Modifier.height(24.dp))
    Image(
        imageVector = ImageVector.vectorResource(id = R.drawable.auth_recovery_password),
        contentDescription = null,
        modifier = Modifier.size(230.dp)
    )
}

@Composable
fun DescriptionRecoverPassword() {
    Spacer(modifier = Modifier.height(32.dp))
    Text(
        text = "Introduce tu email para recuperar tu password y revisa  la bandeja de entrada de tu correo.",
        modifier = Modifier
            .fillMaxWidth(),
        textAlign = TextAlign.Justify,
        style = MaterialTheme.typography.bodyLarge
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailRecoveryPassword(
    emailRecoveryPassword: String,
    onTextFieldEmailRecoveryChange: (String) -> Unit,
    keyboardController: SoftwareKeyboardController?,
    recoveryPasswordErrorsUiState: ListErrorRecoveryPasswordUiState,
    clearEmailRecovery: () -> Unit
) {
    var isFocusedEmailRecovery by rememberSaveable { mutableStateOf(false) }
    val interactionSourceEmail = remember { MutableInteractionSource() }
    val visualTransformationEmail: VisualTransformation = VisualTransformation.None
    var isErrorValidationEmailRecovery = false
    var validationField = false

    recoveryPasswordErrorsUiState.RecoveryPassword.forEach { item ->
        if (item.titleError == Constants.EMAIL_RECOVERY_PASSWORD) {
            isErrorValidationEmailRecovery = item.showErrorFieldBorder
            validationField = item.validationStatusField
        }
    }

    Spacer(modifier = Modifier.height(20.dp))

    //input EmailRegister
    BasicTextField(
        value = emailRecoveryPassword,
        onValueChange = {
            onTextFieldEmailRecoveryChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clickable { }
            .onFocusChanged {
                isFocusedEmailRecovery = it.isFocused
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
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(
            onDone = {
                keyboardController!!.hide()
            }
        ),
        singleLine = true,
        maxLines = 1,
        visualTransformation = visualTransformationEmail,
        interactionSource = interactionSourceEmail,
        cursorBrush = SolidColor(Color.Black)
    ) { innerTextField ->
        OutlinedTextFieldDefaults.DecorationBox(
            value = emailRecoveryPassword,
            innerTextField = {
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationEmail,
            interactionSource = interactionSourceEmail,
            isError = if (isFocusedEmailRecovery) {
                isErrorValidationEmailRecovery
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
                if (isFocusedEmailRecovery && emailRecoveryPassword.isNotEmpty()) {
                    IconButton(
                        onClick = { clearEmailRecovery() },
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
                    isError = if (isFocusedEmailRecovery) {
                        isErrorValidationEmailRecovery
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

    if (!validationField && isFocusedEmailRecovery && isErrorValidationEmailRecovery) {
        Column {
            recoveryPasswordErrorsUiState.RecoveryPassword[0].listErrorsRegisterUiState.forEach { item ->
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
fun ButtonRecoveryPasswordNextEnable(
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
            containerColor = Color(0xFFFF5E00),
            contentColor = Color(0XFFFFFFFF)
        )
    ) {
        Text(text = "Recuperar Clave", fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ObserverResponseStatusRecovery(
    uiStateResponseLogin: StateNetwork<Boolean>,
    snackbarHostState: SnackbarHostState,
    showLoadingProgress: (Boolean) -> Unit,
    navigateToLogin: (buttonNavigate: Boolean) -> Unit) {

    when (uiStateResponseLogin) {

        is StateNetwork.Loading -> {
            showLoadingProgress(true)
        }

        is StateNetwork.Success -> {
            navigateToLogin(false)
        }

        is StateNetwork.Error -> {
            val messageError = uiStateResponseLogin.message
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
fun CircularProgressIndicatorRecovery(statusLoading: Boolean) {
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
