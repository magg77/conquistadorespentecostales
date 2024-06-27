package com.maggiver.conquistadorespentecostales.appCore.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.maggiver.conquistadorespentecostales.appCore.activity.ActivityCallback
import com.maggiver.conquistadorespentecostales.appCore.navigation.routes.RootGraph
import com.maggiver.conquistadorespentecostales.appCore.navigation.routes.RoustesMaster
import com.maggiver.conquistadorespentecostales.cart.CartScreen
import com.maggiver.conquistadorespentecostales.home.ui.HomeDetailScreen
import com.maggiver.conquistadorespentecostales.home.ui.HomeScreen
import com.maggiver.conquistadorespentecostales.profile.AccountScreen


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
fun NavigationGraphMasterApp(
    activityCallback: ActivityCallback,
    navController: NavHostController = rememberNavController()
) {

    Scaffold(
        modifier = Modifier,
        topBar = {},
        bottomBar = { NavigationBarMaster(navController = navController) },
        content = {
            NavigationMasterApp(
                navController = navController,
                paddingValues = it,
                activityCallback = activityCallback
            )
        }
    )

}

@Composable
fun NavigationBarMaster(navController: NavController) {

    val screens = listOf(
        BottonNavigationItem.Home,
        BottonNavigationItem.Cart,
        BottonNavigationItem.Account
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val bottonBarDestination = screens.any { it.route == currentDestination?.route }
    val selectedItemIndex by rememberSaveable { mutableIntStateOf(0) }

    if (bottonBarDestination) {
        NavigationBar(
            modifier = Modifier,
        ) {
            screens.forEachIndexed { index, item ->
                AddItemNavigation(
                    screen = item,
                    currentDestination = currentDestination,
                    navController = navController
                )
            }
        }
    }
}


sealed class BottonNavigationItem(
    val title: String,
    val route: String,
    val selectedIcon: ImageVector,
    val unSelectedIcon: ImageVector,
    val hasNew: Boolean,
    val badgeCount: Int? = null
) {
    data object Home : BottonNavigationItem(
        title = "Home",
        route = RoustesMaster.HomeRoute.route,
        selectedIcon = Icons.Filled.Home,
        unSelectedIcon = Icons.Outlined.Home,
        hasNew = true
    )

    data object Cart : BottonNavigationItem(
        title = "Cart",
        route = RoustesMaster.CartRoute.route,
        selectedIcon = Icons.Filled.ShoppingCart,
        unSelectedIcon = Icons.Outlined.ShoppingCart,
        hasNew = true,
        badgeCount = 7
    )

    data object Account : BottonNavigationItem(
        title = "Account",
        route = RoustesMaster.AccountRoute.route,
        selectedIcon = Icons.Filled.Person,
        unSelectedIcon = Icons.Outlined.PersonOutline,
        hasNew = true
    )
}

@Composable
fun RowScope.AddItemNavigation(
    screen: BottonNavigationItem,
    currentDestination: NavDestination?,
    navController: NavController
) {

    NavigationBarItem(
        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
        onClick = {
            navController.navigate(screen.route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        },
        icon = {
            BadgedBox(
                badge = {
                    if (screen.badgeCount != null) {
                        Badge() {
                            Text(text = screen.badgeCount.toString())
                        }
                    } else if (screen.hasNew) {
                        Badge()
                    }
                }
            ) {
                Icon(
                    imageVector = if (navController.currentDestination?.route == screen.route) {
                        screen.selectedIcon
                    } else {
                        screen.unSelectedIcon
                    },
                    contentDescription = screen.title
                )
            }
        },
        modifier = Modifier,
        enabled = true,
        label = { Text(text = screen.title) },
        alwaysShowLabel = false,
        colors = NavigationBarItemDefaults.colors(
            /*selectedIconColor = Color(0xFF202020),
            unselectedTextColor = LightColors.textGrey,
            unselectedIconColor = Color.Gray*/
        )
    )
}


@Composable
fun NavigationMasterApp(
    navController: NavHostController,
    paddingValues: PaddingValues,
    activityCallback: ActivityCallback
) {

    NavHost(
        navController = navController,
        startDestination = RoustesMaster.HomeRoute.route,
        route = RootGraph.ROOT_ROUTE_MAIN
    ) {

        composable(RoustesMaster.HomeRoute.route) {
            HomeScreen(navigateToHomeDetail = { navController.navigate(RoustesMaster.HomeDetailRoute.route) })
        }

        composable(RoustesMaster.HomeDetailRoute.route) {
            HomeDetailScreen(
                navigateToHome = {
                    navController.navigate(RoustesMaster.HomeRoute.route) {
                        popUpTo(RoustesMaster.HomeDetailRoute.route) {
                            inclusive = true
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }

        composable(RoustesMaster.CartRoute.route) {
            CartScreen()
        }

        composable(RoustesMaster.AccountRoute.route) {
            AccountScreen(
                navigateToStartApp = {

                    activityCallback.finishActivity()

                    /*val activity: MainActivity = MainActivity()
                    activity.finish()
                    exitProcess(0)*/
                }
            )
        }

    }

}