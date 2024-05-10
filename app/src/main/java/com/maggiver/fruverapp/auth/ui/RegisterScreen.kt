package com.maggiver.fruverapp.auth.ui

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.maggiver.fruverapp.R
import com.maggiver.fruverapp.auth.presentation.AuthViewModel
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
fun RegisterScreen(
    authViewModel: AuthViewModel,
    navigateToMain: () -> Unit,
    navigateToLogin: () -> Unit,
    navigateToForgotePassword: () -> Unit
) {
    Scaffold(modifier = Modifier) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            val authViewModel: AuthViewModel = hiltViewModel<AuthViewModel>()
            //val authViewModelState: AuthViewModel by authViewModel.emailRegister.collectAsStateWithLifecycle("")

            val nameRegister by authViewModel.nameRegister.observeAsState(initial = "")
            val isErrorNameRegister by authViewModel.isErrorNameRegister.observeAsState(initial = false)

            val lastNameRegister = authViewModel.lastNameRegister.observeAsState(initial = "")
            val isErrorLastNameRegister by authViewModel.isErrorLastNameRegister.observeAsState(initial = false)

            val emailRegister = authViewModel.emailRegister.observeAsState(initial = "")
            val isErrorEmailRegister by authViewModel.isErrorEmailRegister.observeAsState(initial = false)

            val buttonRegisterEnable =
                authViewModel.buttonRegisterEnable.collectAsStateWithLifecycle()
            val isLoadingRegister = authViewModel.isProgressBar.observeAsState(initial = false)
            val coroutineScope = rememberCoroutineScope()

            if (isLoadingRegister.value) {
                CircularProgressIndicatorRegister()
            } else {
                TitleRegister()
                IndicatorProgressRegister()
                ImageRegister()

                NameRegister(
                    nameRegister = nameRegister,
                    isErrorNameRegister = isErrorNameRegister,
                    clearNameRegister = { authViewModel.clearNameRegister() },
                    onTextFieldNameRegisterChange = { authViewModel.onTextFieldNameRegisterChange(it) }
                )

                LastNameRegister(
                    lastNameRegister = lastNameRegister,
                    isErrorLastNameRegister = isErrorLastNameRegister,
                    clearLastNameRegister = { authViewModel.clearLastNameRegister() },
                    onTextFieldLastNameRegisterChange = {
                        authViewModel.onTextFieldLastNameRegisterChange(
                            it
                        )
                    }
                )

                EmailRegister(
                    emailRegister = emailRegister,
                    isErrorEmailRegister = isErrorEmailRegister,
                    clearEmailRegister = { authViewModel.clearEmailRegister() },
                    onTextFieldEmailRegisterChange = {
                        authViewModel.onTextFieldEmailRegisterChange(
                            it
                        )
                    }
                )

                //DescriptionRegister()
                GoToRegisterButton(buttonRegisterEnable) {
                    coroutineScope.launch {
                        authViewModel.goToRegisterButtonNext()
                    }
                }
                GoToLoginAccount()
            }


        }
    }
}

@Composable
fun CircularProgressIndicatorRegister() {
    Box(modifier = Modifier.fillMaxSize()) {
        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
    }
}

@Composable
fun TitleRegister() {
    Spacer(modifier = Modifier.height(8.dp))
    Text(text = "Registrarse", style = MaterialTheme.typography.headlineSmall)
}

@Composable
fun IndicatorProgressRegister() {
    Spacer(modifier = Modifier.height(24.dp))
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .width(80.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFF5E00))
                .border(1.dp, Color.Unspecified, RoundedCornerShape(8.dp))
        )
        Box(
            modifier = Modifier
                .padding(start = 8.dp)
                .width(50.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF3F3F3))
                .border(1.dp, Color(0XFFA4A4A4), RoundedCornerShape(8.dp))
        )
        Box(
            modifier = Modifier
                .padding(start = 8.dp)
                .width(50.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF3F3F3))
                .border(1.dp, Color(0XFFA4A4A4), RoundedCornerShape(8.dp))
        )
        Box(
            modifier = Modifier
                .padding(start = 8.dp)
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
    Spacer(modifier = Modifier.height(0.dp))
    Image(
        imageVector = ImageVector.vectorResource(id = R.drawable.auth_register_phone),
        contentDescription = null,
        modifier = Modifier
            .size(230.dp)
        //.border(1.dp, Color.Black, RectangleShape)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NameRegister(
    nameRegister: String,
    isErrorNameRegister: Boolean,
    clearNameRegister: () -> Unit,
    onTextFieldNameRegisterChange: (String) -> Unit,
) {
    var isFocusedNameRegister by rememberSaveable { mutableStateOf(false) }
    val interactionSourceName = remember { MutableInteractionSource() }
    val visualTransformationName: VisualTransformation = VisualTransformation.None

    Spacer(modifier = Modifier.height(0.dp))
    //input phoneNumber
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
            capitalization = KeyboardCapitalization.Sentences,
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        ),
        keyboardActions = KeyboardActions(
            onNext = {
                //IME_ACTION_NEXT  -  IME_ACTION_DONE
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
            visualTransformation = visualTransformationName,
            interactionSource = interactionSourceName,
            isError = !isErrorNameRegister,
            placeholder = {
                Text(
                    text = "Nombre",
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
            contentPadding = PaddingValues(start = 16.dp),
            // update border thickness and shape
            container = {
                OutlinedTextFieldDefaults.Container(
                    enabled = true,
                    isError = !isErrorNameRegister,
                    interactionSource = interactionSourceName,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF000000),
                        unfocusedBorderColor = Color(0xFF313131),
                        focusedContainerColor = Color(0xFFF8F8F8),
                        unfocusedContainerColor = Color(0xFFF2F2F2),
                        errorBorderColor = Color(0xFFB00020),
                        errorContainerColor = Color(0xFFE6E6E6)
                    ),
                    shape = RoundedCornerShape(8.dp) //OutlinedTextFieldDefaults.shape
                )
            }
        )
    }//END name register

    if (!isErrorNameRegister && isFocusedNameRegister) {
        Text(
            text = "Ingresa  un nombre valido",
            modifier = Modifier
                .padding(top = 4.dp)
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Start
        )
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LastNameRegister(
    lastNameRegister: State<String>,
    isErrorLastNameRegister: Boolean,
    clearLastNameRegister: () -> Unit,
    onTextFieldLastNameRegisterChange: (String) -> Unit
) {
    var isFocusedLastNameRegister by rememberSaveable { mutableStateOf(false) }
    val interactionSourceLastName = remember { MutableInteractionSource() }
    val visualTransformationLastName: VisualTransformation = VisualTransformation.None

    Spacer(modifier = Modifier.height(16.dp))
    //input last name register
    BasicTextField(
        value = lastNameRegister.value,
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
            capitalization = KeyboardCapitalization.Sentences,
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        ),
        keyboardActions = KeyboardActions(
            onNext = {
                //IME_ACTION_NEXT  -  IME_ACTION_DONE
            }
        ),
        singleLine = true,
        maxLines = 1,
        visualTransformation = visualTransformationLastName,
        interactionSource = interactionSourceLastName,
        cursorBrush = SolidColor(Color.Black)
    ) { innerTextField ->
        OutlinedTextFieldDefaults.DecorationBox(
            value = lastNameRegister.value,
            innerTextField = {
                innerTextField()
            },
            enabled = true,
            singleLine = true,
            visualTransformation = visualTransformationLastName,
            interactionSource = interactionSourceLastName,
            isError = !isErrorLastNameRegister,
            placeholder = {
                Text(
                    text = "Apellido",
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
                    imageVector = Icons.Outlined.Person,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp, end = 8.dp)
                        .size(32.dp),
                    tint = Color.Unspecified
                )
            },
            trailingIcon = {
                if (isFocusedLastNameRegister && lastNameRegister.value.isNotEmpty()) {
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
            contentPadding = PaddingValues(start = 16.dp),
            // update border thickness and shape
            container = {
                OutlinedTextFieldDefaults.Container(
                    enabled = true,
                    isError = !isErrorLastNameRegister,
                    interactionSource = interactionSourceLastName,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF000000),
                        unfocusedBorderColor = Color(0xFF313131),
                        focusedContainerColor = Color(0xFFF8F8F8),
                        unfocusedContainerColor = Color(0xFFF2F2F2),
                        errorBorderColor = Color(0xFFB00020),
                        errorContainerColor = Color(0xFFE6E6E6)
                    ),
                    shape = RoundedCornerShape(8.dp) //OutlinedTextFieldDefaults.shape
                )
            }
        )
    }//END last name

    if (!isErrorLastNameRegister && isFocusedLastNameRegister) {
        Text(
            text = "Ingresa  un Apellido valido",
            modifier = Modifier
                .padding(top = 4.dp)
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Start
        )
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailRegister(
    emailRegister: State<String>,
    isErrorEmailRegister: Boolean,
    clearEmailRegister: () -> Unit,
    onTextFieldEmailRegisterChange: (String) -> Unit,
) {
    var isFocusedEmailRegister by rememberSaveable { mutableStateOf(false) }
    val interactionSourceEmail = remember { MutableInteractionSource() }
    val visualTransformationEmail: VisualTransformation = VisualTransformation.None

    Spacer(modifier = Modifier.height(16.dp))
    //input last name register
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
                //IME_ACTION_NEXT  -  IME_ACTION_DONE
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
            isError = !isErrorEmailRegister,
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
                    isError = !isErrorEmailRegister,
                    interactionSource = interactionSourceEmail,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF000000),
                        unfocusedBorderColor = Color(0xFF313131),
                        focusedContainerColor = Color(0xFFF8F8F8),
                        unfocusedContainerColor = Color(0xFFF2F2F2),
                        errorBorderColor = Color(0xFFB00020),
                        errorContainerColor = Color(0xFFE6E6E6)
                    ),
                    shape = RoundedCornerShape(8.dp) //OutlinedTextFieldDefaults.shape
                )
            }
        )
    }//END email register

    if (!isErrorEmailRegister && isFocusedEmailRegister) {
        Text(
            text = "Ingresa  un Email valido",
            modifier = Modifier
                .padding(top = 4.dp)
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Start
        )
    }
}

@Composable
fun DescriptionRegister() {
    Spacer(modifier = Modifier.height(32.dp))
    Text(
        text = "Necesitamos verificar tu Email. Le enviaremos un correo de verificación, revisalo.",
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Start,
        style = MaterialTheme.typography.bodyLarge
    )
}

@Composable
fun GoToRegisterButton(buttonRegisterEnable: State<Boolean>, goToRegisterButton: () -> Unit) {
    Spacer(modifier = Modifier.height(32.dp))
    Button(
        onClick = { goToRegisterButton() },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = buttonRegisterEnable.value,
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color(0xFFFF5E00),
            contentColor = Color(0XFFFFFFFF)
        )
    ) {
        Text(text = "Siguiente", fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun GoToLoginAccount() {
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
            modifier = Modifier.padding(start = 8.dp),
            color = Color(0XFFFF5E00),
            textDecoration = TextDecoration.Underline,
            textAlign = TextAlign.End,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
