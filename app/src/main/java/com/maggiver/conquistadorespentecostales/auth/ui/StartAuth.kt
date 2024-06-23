package com.maggiver.conquistadorespentecostales.auth.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maggiver.conquistadorespentecostales.R


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 06,mayo,2024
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
fun StartAuth(
    navigateToLogin: () -> Unit,
    navigateToRegister: () -> Unit
) {

    Scaffold(modifier = Modifier) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            ImagenStartAuth()
            TituloStartAuth()
            DescriptionStartAuth()
            GoToRegister { navigateToRegister() }
            GoToSingIn { navigateToLogin() }
        }
    }
}

@Composable
fun ImagenStartAuth() {
    Spacer(modifier = Modifier.height(32.dp))
    Image(
        imageVector = ImageVector.vectorResource(id = R.drawable.auth_start_car),
        contentDescription = null,
        modifier = Modifier.size(280.dp)
    )
}

@Composable
fun TituloStartAuth() {
    Spacer(modifier = Modifier.height(32.dp))
    Text(
        text = "¡Relajarse y a comprar!",
        style = MaterialTheme.typography.titleMedium
    )
}

@Composable
fun DescriptionStartAuth() {
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = "Compre en línea y reciba tu pedido desde las tiendas hasta su hogar en tan solo 1 hora",
        modifier = Modifier.padding(start = 32.dp, end = 32.dp),
        color = Color(0XFF7F4E1D),
        textAlign = TextAlign.Justify,
        style = MaterialTheme.typography.bodyLarge
    )
}

@Composable
fun GoToRegister(navigateToRegister: () -> Unit) {
    Spacer(modifier = Modifier.height(64.dp))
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
        Text(text = "Crear cuenta", fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun GoToSingIn(navigateToLogin: () -> Unit) {
    Spacer(modifier = Modifier.height(16.dp))
    Button(
        onClick = { navigateToLogin() },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color(0XFFFFFFFF),
            contentColor = Color(0xFFFF5E00)
        ),
        border = BorderStroke(1.dp, SolidColor(Color(0xFFFF5E00)))
    ) {
        Text(text = "Iniciar Sesión", fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}
