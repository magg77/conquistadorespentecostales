package com.maggiver.conquistadorespentecostales.auth.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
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
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.maggiver.conquistadorespentecostales.R
import com.maggiver.conquistadorespentecostales.appCore.navigation.routes.RoutesAuth
import com.maggiver.conquistadorespentecostales.appCore.valueObject.Constants
import com.maggiver.conquistadorespentecostales.appCore.valueObject.StateNetwork
import com.maggiver.conquistadorespentecostales.auth.presentation.AuthViewModel
import com.maggiver.conquistadorespentecostales.auth.presentation.ListErrorRegisterPersonalDataUiState
import kotlinx.coroutines.launch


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
fun PersonalDataScreen(navigateToMasterApp: () -> Unit, navController: NavController) {

    //vars locales
    val authViewModel: AuthViewModel = hiltViewModel<AuthViewModel>()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showLoadingProgress by remember { mutableStateOf(false) }
    var showDialogFullScreen by remember { mutableStateOf(false) }
    var buttonClickNavigate by remember { mutableStateOf(false) }

    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current


    //observables e interaction user
    val nameRegister = authViewModel.nameRegister.observeAsState(initial = "")
    val lastNameRegister = authViewModel.lastNameRegister.observeAsState(initial = "")
    val buttonRegisterPersonalDataNextEnable by authViewModel.buttonRegisterPersonalDataNextEnable.collectAsStateWithLifecycle()


    //handleStatusUI
    val registerPersonalDataErrorsUiState =
        authViewModel.registerPersonalDataErrorsUiState.observeAsState(initial = ListErrorRegisterPersonalDataUiState())


    //state response request network
    val uiStateResponseRegister =
        authViewModel.uiStateResponseRegister.collectAsStateWithLifecycle().value



    Scaffold(
        modifier = Modifier
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (buttonClickNavigate) {
                ObserverResponseStatusPersonalData(
                    uiStateResponseRegister = uiStateResponseRegister,
                    snackbarHostState = snackbarHostState,
                    showLoadingProgress = { showLoadingProgress = it },
                    navigateToDataPersonalScreen = {
                        buttonClickNavigate = false
                        navigateToMasterApp()
                    }
                )
            }

            CircularProgressIndicatorPersonalData(showLoadingProgress)

            BackHandler(
                onBack = {
                    if (navController.previousBackStackEntry?.destination?.route == "${RoutesAuth.ValidateEmailRoute.route}/{emailRegister}") {
                        //Log.i("back", "ruta anterior: ${navController.currentBackStack}")
                        //navController.popBackStack(RoutesAuth.StartRouteAuth.route, inclusive = false)

                        showDialogFullScreen = true
                    }

                }
            )

            DialogPersonalDataRegister(
                showDialogFullScreen = showDialogFullScreen,
                onConfirmation = {

                    //eliminar correo de authentication firebase

                    showDialogFullScreen = it
                    navController.popBackStack(
                        route = RoutesAuth.RegisterRoute.route,
                        inclusive = true,
                        saveState = false
                    )
                },
                dismissButton = {
                    showDialogFullScreen = it
                }
            )


            TitleValidatePersonalData()
            IndicatorProgressValidatePersonalData()
            ImageRegisterPersonalData()
            DescriptionPersonalData()

            NameRegister(
                nameRegister = nameRegister.value,
                onTextFieldNameRegisterChange = { authViewModel.onTextFieldNameRegisterChange(it) },
                focusManager = focusManager,
                registerPersonalDataErrorsUiState = registerPersonalDataErrorsUiState.value,
                clearNameRegister = { authViewModel.clearNameRegister() }
            )

            LastNameRegister(
                lastNameRegister = lastNameRegister.value,
                onTextFieldLastNameRegisterChange = { authViewModel.onTextFieldLastNameRegisterChange(it) },
                keyboardController = keyboardController,
                registerPersonalDataErrorsUiState = registerPersonalDataErrorsUiState.value,
                clearLastNameRegister = { authViewModel.clearLastNamedRegister() }
            )

            ButtonRegisterPersonalDataNextEnable(
                buttonRegisterPersonalDataNextEnable = buttonRegisterPersonalDataNextEnable,
                buttonClickNavigate = { buttonClickNavigate = it },
                buttonRegisterPersonalDataNext = {
                    coroutineScope.launch {
                        authViewModel.registerPersonalData(nameRegister.value, lastNameRegister.value)
                    }
                }
            )


        }
    }
}


@Composable
fun TitleValidatePersonalData() {
    Spacer(modifier = Modifier.height(8.dp))

    Text(text = "Crear cuenta", style = MaterialTheme.typography.headlineSmall)
}

@Composable
fun IndicatorProgressValidatePersonalData() {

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
    }
}

@Composable
fun ImageRegisterPersonalData() {

    Spacer(modifier = Modifier.height(0.dp))
    Image(
        imageVector = ImageVector.vectorResource(id = R.drawable.auth_register_personal_data),
        contentDescription = null,
        modifier = Modifier
            .size(280.dp)
    )

}

@Composable
fun DescriptionPersonalData() {

    Spacer(modifier = Modifier.height(0.dp))

    Text(
        text = "¡Hola, como te llamas!",
        modifier = Modifier
            .fillMaxWidth(),
        fontSize = 22.sp,
        textAlign = TextAlign.Justify,
        fontWeight = FontWeight.Thin,
        style = MaterialTheme.typography.bodyLarge
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NameRegister(
    nameRegister: String,
    onTextFieldNameRegisterChange: (String) -> Unit,
    focusManager: FocusManager,
    registerPersonalDataErrorsUiState: ListErrorRegisterPersonalDataUiState,
    clearNameRegister: () -> Unit
) {

    var isFocusedNameRegister by rememberSaveable { mutableStateOf(false) }
    val interactionSourceName = remember { MutableInteractionSource() }
    val visualTransformationName: VisualTransformation = VisualTransformation.None

    var isErrorValidationNameRegister = false
    var validationField = false

    registerPersonalDataErrorsUiState.PersonalDataUiState.forEach { item ->
        if (item.titleError == Constants.NAME_REGISTER) {
            isErrorValidationNameRegister = item.showErrorFieldBorder
            validationField = item.validationStatusField
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    //input name register
    BasicTextField(
        value = nameRegister,
        onValueChange = {
            onTextFieldNameRegisterChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clickable { }
            .onFocusChanged {
                isFocusedNameRegister = it.isFocused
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
            capitalization = KeyboardCapitalization.Words,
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
        visualTransformation = visualTransformationName,
        interactionSource = interactionSourceName,
        cursorBrush = SolidColor(Color.Black)
    ) { innerTextField ->
        OutlinedTextFieldDefaults.DecorationBox(
            value = nameRegister,
            innerTextField = {
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationName,
            interactionSource = interactionSourceName,
            isError = if (isFocusedNameRegister) {
                isErrorValidationNameRegister
            } else {
                false
            },
            placeholder = {
                Text(
                    text = "Name",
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
                    imageVector = Icons.Outlined.PersonOutline,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp, end = 8.dp)
                        .size(32.dp),
                    tint = Color.Unspecified
                )
            },
            trailingIcon = {
                if (isFocusedNameRegister && nameRegister.isNotEmpty()) {
                    IconButton(
                        onClick = { clearNameRegister() },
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
                    isError = if (isFocusedNameRegister) {
                        isErrorValidationNameRegister
                    } else {
                        false
                    },
                    interactionSource = interactionSourceName,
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
    }//END name register

    if (!validationField && isFocusedNameRegister && isErrorValidationNameRegister) {
        Column {
            registerPersonalDataErrorsUiState.PersonalDataUiState[0].listErrorsRegisterUiState.forEach { item ->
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
fun LastNameRegister(
    lastNameRegister: String,
    onTextFieldLastNameRegisterChange: (String) -> Unit,
    keyboardController: SoftwareKeyboardController?,
    registerPersonalDataErrorsUiState: ListErrorRegisterPersonalDataUiState,
    clearLastNameRegister: () -> Unit
) {

    var isFocusedLastNameRegister by rememberSaveable { mutableStateOf(false) }
    val interactionSourceLastName = remember { MutableInteractionSource() }
    val visualTransformationLastName: VisualTransformation = VisualTransformation.None

    var isErrorValidationLastNameRegister = false
    var validationField = false

    registerPersonalDataErrorsUiState.PersonalDataUiState.forEach { item ->
        if (item.titleError == Constants.LAST_NAME_REGISTER) {
            isErrorValidationLastNameRegister = item.showErrorFieldBorder
            validationField = item.validationStatusField
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    //input last name
    BasicTextField(
        value = lastNameRegister,
        onValueChange = {
            onTextFieldLastNameRegisterChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clickable { }
            .onFocusChanged {
                isFocusedLastNameRegister = it.isFocused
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
            capitalization = KeyboardCapitalization.Words,
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(
            onDone = {
                keyboardController?.hide()
            }
        ),
        singleLine = true,
        maxLines = 1,
        visualTransformation = visualTransformationLastName,
        interactionSource = interactionSourceLastName,
        cursorBrush = SolidColor(Color.Black)
    ) { innerTextField ->
        OutlinedTextFieldDefaults.DecorationBox(
            value = lastNameRegister,
            innerTextField = {
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationLastName,
            interactionSource = interactionSourceLastName,
            isError = if (isFocusedLastNameRegister) {
                isErrorValidationLastNameRegister
            } else {
                false
            },
            placeholder = {
                Text(
                    text = "Apellidos",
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
                    imageVector = Icons.Outlined.PersonOutline,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp, end = 8.dp)
                        .size(32.dp),
                    tint = Color.Unspecified
                )
            },
            trailingIcon = {
                if (isFocusedLastNameRegister && lastNameRegister.isNotEmpty()) {
                    IconButton(
                        onClick = { clearLastNameRegister() },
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
                    isError = if (isFocusedLastNameRegister) {
                        isErrorValidationLastNameRegister
                    } else {
                        false
                    },
                    interactionSource = interactionSourceLastName,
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
    }//END last name register

    if (!validationField && isFocusedLastNameRegister && isErrorValidationLastNameRegister) {
        Column {
            registerPersonalDataErrorsUiState.PersonalDataUiState[1].listErrorsRegisterUiState.forEach { item ->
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
fun ButtonRegisterPersonalDataNextEnable(
    buttonRegisterPersonalDataNextEnable: Boolean,
    buttonClickNavigate: (Boolean) -> Unit,
    buttonRegisterPersonalDataNext: () -> Unit
) {

    Spacer(modifier = Modifier.height(32.dp))

    Button(
        onClick = {
            buttonRegisterPersonalDataNext()
            buttonClickNavigate(true)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = buttonRegisterPersonalDataNextEnable,
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color(0xFFFF5E00),
            contentColor = Color(0XFFFFFFFF)
        )
    ) {
        Text(text = "Siguiente", fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun DialogPersonalDataRegister(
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
                        text = "Estas a punto de terminar tu registro. ¿Deseas salir?",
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

@Composable
fun ObserverResponseStatusPersonalData(
    uiStateResponseRegister: StateNetwork<Boolean>,
    snackbarHostState: SnackbarHostState,
    showLoadingProgress: (Boolean) -> Unit,
    navigateToDataPersonalScreen: () -> Unit
) {

    when (uiStateResponseRegister) {

        is StateNetwork.Loading -> {
            showLoadingProgress(true)
        }

        is StateNetwork.Success -> {
            navigateToDataPersonalScreen()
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

@Composable
fun CircularProgressIndicatorPersonalData(statusLoading: Boolean) {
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