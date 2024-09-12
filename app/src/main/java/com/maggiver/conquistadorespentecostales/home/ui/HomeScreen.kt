package com.maggiver.conquistadorespentecostales.home.ui

import android.R
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.FloatingActionButtonElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.DefaultStrokeLineCap
import androidx.compose.ui.graphics.vector.DefaultStrokeLineJoin
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.maggiver.conquistadorespentecostales.home.presentation.HomeViewModel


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

@Preview()
@Composable
fun HomeScreenPreview() {
    HomeScreen({})
}

@Composable
fun HomeScreen(
    navigateToHomeDetail: () -> Unit,
    lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current
) {

    //vars locales
    val homeViewModel: HomeViewModel = hiltViewModel<HomeViewModel>()
    val snackbarHostState = remember { SnackbarHostState() }


    //state response request network
    val listMunicipiosAttendance by homeViewModel.listMunicipiosAttendance.observeAsState(initial = mutableListOf())

    DisposableEffect(lifecycleOwner) {
        // Create an observer that triggers our remembered callbacks
        // for sending analytics events

        val observer = LifecycleEventObserver { source, event ->

            if (event == Lifecycle.Event.ON_RESUME) {

            }

        }


        // Add the observer to the lifecycle
        lifecycleOwner.lifecycle.addObserver(observer)

        // When the effect leaves the Composition, remove the observer
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Scaffold(
        modifier = Modifier
            .padding(bottom = 64.dp)
            .background(Color(0xFF686868)),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navigateToHomeDetail() },
                modifier = Modifier.padding(bottom = 32.dp),
                containerColor = Color(0xFFFF0000),
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(12.dp),
                content = {
                    Icon(
                        Icons.Filled.FavoriteBorder,
                        contentDescription = "Edit",
                        tint = Color.White
                    )
                    Text(text = " Registrarme", style = MaterialTheme.typography.bodyMedium)
                }
            )
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 64.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TitleHome()

            Spacer(modifier = Modifier.height(48.dp))

            var listSortd = listMunicipiosAttendance.sortedByDescending {
                it.asistenciaMunicipio
            }
            listSortd.forEachIndexed { index, countAttendance ->

                //Log.i("porcentaje", "municipio = ${countAttendance.municipio} - asistenciaMunicipio = ${countAttendance.asistenciaMunicipio} - asistenciaTotal = ${countAttendance.asistenciaTotal}")

                Text(
                    text = "${countAttendance.municipio} : ${countAttendance.asistenciaMunicipio}",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start,
                    style = MaterialTheme.typography.headlineSmall
                )

                var porcentaje =
                    (((countAttendance.asistenciaMunicipio.toFloat() * 100) / countAttendance.asistenciaTotal) / 100)
                //Log.i("porcentaje", "porcentaje = $porcentaje")

                LinearProgressIndicator(
                    progress = { porcentaje },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(8.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    color = Color(0xFFFF0000),
                    trackColor = Color(0xFFEEE1E1),
                    StrokeCap.Butt,
                    gapSize = 0.dp,
                )

            }

        }

    }


}

@Composable
fun TitleHome() {

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "Asistencia de Conquistadores por Municipio",
        style = MaterialTheme.typography.headlineSmall
    )
}
