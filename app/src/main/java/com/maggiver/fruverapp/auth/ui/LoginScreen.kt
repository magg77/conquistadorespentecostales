package com.maggiver.fruverapp.auth.ui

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maggiver.fruverapp.R
import com.maggiver.fruverapp.appCore.utils.NumberPhoneInputVisualTransformation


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

@Preview
@Composable
fun ShowLogin() {
    LoginScreen(navigateToMain = { /*TODO*/ }, navigateToRegister = { /*TODO*/ }) {

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    navigateToMain: () -> Unit,
    navigateToRegister: () -> Unit,
    navigateToForgotePassword: () -> Unit
) {
    //Modifier.fillMaxSize().padding(dimensionResource(R.dimen.padding_medium))

    Scaffold(
        modifier = Modifier
    ) { it ->

        var phoneNumber by remember { mutableStateOf("") }
        var isErrorNumber by remember { mutableStateOf(false) }
        val interactionSourceNumber = remember { MutableInteractionSource() }

        var password by remember { mutableStateOf("") }
        var isErrorPassword by remember { mutableStateOf(false) }
        var passwordVisibility by remember { mutableStateOf(false) }
        val interactionSourcePassword = remember { MutableInteractionSource() }
        val visualTransformation: NumberPhoneInputVisualTransformation = NumberPhoneInputVisualTransformation(true)

        var isFocusedCard by remember { mutableStateOf(false) }
        var searchQuery by remember { mutableStateOf("") }

        Column(Modifier.padding(it)) {}

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Iniciar sesión", style = MaterialTheme.typography.headlineSmall)

            Spacer(modifier = Modifier.height(24.dp))
            Image(
                imageVector = ImageVector.vectorResource(id = R.drawable.login_icon),
                contentDescription = null,
                modifier = Modifier.size(180.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))
            Text(
                modifier = Modifier
                    .fillMaxWidth(),
                text = "Introduce tu número de teléfono y contraseña para acceder a su cuenta.",
                textAlign = TextAlign.Justify,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(32.dp))
            //input phoneNumber
            BasicTextField(
                value = phoneNumber,
                onValueChange = {
                    phoneNumber = it
                    isErrorNumber = false
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clickable { }
                    .onFocusChanged {
                        isFocusedCard = it.isFocused
                    },
                enabled = true,
                readOnly = false,
                textStyle = TextStyle(
                    fontStyle = FontStyle.Normal,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = {

                    }
                ),
                singleLine = true,
                maxLines = 1,
                visualTransformation = visualTransformation,
                interactionSource = interactionSourceNumber,
                cursorBrush = SolidColor(Color.Black)
            ) { innerTextField ->
                OutlinedTextFieldDefaults.DecorationBox(
                    value = phoneNumber,
                    innerTextField = {
                        innerTextField()
                    },
                    enabled = true,
                    singleLine = true,
                    visualTransformation = visualTransformation,
                    interactionSource = interactionSourceNumber,
                    isError = isErrorNumber,
                    placeholder = {
                        Text(
                            text = "Celular",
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
                            imageVector = ImageVector.vectorResource(R.drawable.login_bandera),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(start = 16.dp, end = 8.dp)
                                .size(32.dp),
                            tint = Color.Unspecified
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Black,
                        unfocusedBorderColor = Color.Black,
                    ),
                    contentPadding = PaddingValues(start = 16.dp),
                    // update border thickness and shape
                    container = {
                        OutlinedTextFieldDefaults.ContainerBox(
                            enabled = true,
                            isError = isErrorNumber,
                            interactionSource = interactionSourceNumber,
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
            }//END phoneNumber

            Spacer(modifier = Modifier.height(16.dp))
            //input password
            BasicTextField(
                value = password,
                onValueChange = {
                    password = it
                    isErrorPassword = false
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clickable { }
                    .onFocusChanged {
                        isFocusedCard = it.isFocused
                    },
                interactionSource = interactionSourcePassword,
                enabled = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                textStyle = TextStyle(
                    fontStyle = FontStyle.Normal,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                ),
                singleLine = true,
                cursorBrush = SolidColor(Color.Black),
                visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation()
            ) { innerTextField ->
                OutlinedTextFieldDefaults.DecorationBox(value = password,
                    innerTextField = {
                        innerTextField()
                    },
                    enabled = true,
                    singleLine = true,
                    isError = isErrorPassword,
                    placeholder = {
                        Text(
                            text = "Clave",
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
                            imageVector = Icons.Filled.Lock,
                            contentDescription = null,
                            modifier = Modifier
                                .padding(start = 16.dp, end = 8.dp)
                                .size(32.dp),
                            tint = Color(0xFFFF5E00)
                        )
                    },
                    trailingIcon = {
                        IconButton(
                            onClick = { passwordVisibility = !passwordVisibility },
                            modifier = Modifier.size(25.dp)
                        ) {
                            Icon(
                                imageVector = if (passwordVisibility) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = null,
                                tint = if (isFocusedCard) {
                                    Color(0xFF585858)
                                } else {
                                    //LocalContentColor.current.copy(alpha = 0.7f)
                                    Color(0XFF7F4E1D)
                                },
                            )
                        }
                    },
                    visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
                    interactionSource = interactionSourcePassword,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Black,
                        unfocusedBorderColor = Color.Black,
                    ),
                    contentPadding = PaddingValues(start = 16.dp),
                    // update border thickness and shape
                    container = {
                        OutlinedTextFieldDefaults.ContainerBox(
                            enabled = true,
                            isError = isErrorPassword,
                            interactionSource = interactionSourcePassword,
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
            }//END input password

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Has olvidado tu contraseña",
                modifier = Modifier.fillMaxWidth(),
                color = Color(0XFFFF5E00),
                textDecoration = TextDecoration.Underline,
                textAlign = TextAlign.End,
                style = MaterialTheme.typography.bodyMedium,

            )

            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navigateToRegister() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.elevatedButtonColors(
                    containerColor = Color(0xFFFF5E00),
                    contentColor = Color(0XFFFFFFFF)
                )
            ) {
                Text(text = "Enviar", fontSize = 16.sp)
            }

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
                    modifier = Modifier.padding(start = 8.dp),
                    color = Color(0XFFFF5E00),
                    textDecoration = TextDecoration.Underline,
                    textAlign = TextAlign.End,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }


    }

}

fun handleSearch(query: String) {
    // Implement your search logic here
    // You can use the query parameter to perform the search operation
    // For example, you can launch a new screen or update a list based on the search query
}