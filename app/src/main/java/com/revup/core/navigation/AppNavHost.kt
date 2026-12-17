package com.revup.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.revup.features.auth.presentation.LoginScreen
import com.revup.features.citasolicitada.presentation.CitaSolicitadaScreen
import com.revup.features.chattaller.presentation.ChatTallerScreen
import com.revup.features.crearcuenta.presentation.CrearCuentaScreen
import com.revup.features.elegirdia.presentation.ElegirDiaScreen
import com.revup.features.elegirhora.presentation.ElegirHoraScreen
import com.revup.features.fichataller.presentation.FichaTallerScreen
import com.revup.features.home.presentation.HomeScreen
import com.revup.features.iniciosesion.presentation.InicioSesionScreen
import com.revup.features.miscoches.presentation.MisCochesScreen
import com.revup.features.miscitas.presentation.MisCitasScreen
import com.revup.features.perfil.presentation.PerfilScreen
import com.revup.features.reparaciones.presentation.ReparacionesScreen
import com.revup.features.seguimiento.presentation.SeguimientoScreen
import com.revup.features.talleres.presentation.TalleresScreen

@Composable
fun AppNavHost(
    startDestination: String,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Routes.Login.route) {
            LoginScreen(
                onAcceder = {
                    navController.navigate(Routes.InicioSesion.route)
                }
            )
        }

        composable(Routes.InicioSesion.route) {
            InicioSesionScreen(
                onVolver = {
                    navController.popBackStack()
                },
                toRegister = {
                    navController.navigate(Routes.CrearCuenta.route)
                },
                toHome = {
                    navController.navigate(Routes.Talleres.route) {
                        popUpTo(Routes.Login.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.CrearCuenta.route) {
            CrearCuentaScreen(
                onVolver = {
                    navController.popBackStack()
                },
                onIniciarSesion = {
                    navController.navigate(Routes.InicioSesion.route) {
                        popUpTo(Routes.CrearCuenta.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.Home.route) {
            HomeScreen(
                onTalleres = {
                    navController.navigate(Routes.Talleres.route)
                },
                onMisCoches = {
                    navController.navigate(Routes.Reparaciones.route)
                },
                onPerfil = {
                    navController.navigate(Routes.Perfil.route)
                }
            )
        }

        composable(Routes.Reparaciones.route) {
            ReparacionesScreen(
                onTalleres = {
                    navController.navigate(Routes.Talleres.route)
                },
                onMisCoches = {
                    navController.navigate(Routes.MisCoches.route)
                },
                onPerfil = {
                    navController.navigate(Routes.Perfil.route)
                }
            )
        }

        composable(Routes.Talleres.route) {
            TalleresScreen(
                onVerTaller = { tallerId, nombre ->
                    navController.navigate(Routes.FichaTaller(tallerId,nombre))
                },
                onTalleres = {},
                onMisCoches = {
                    navController.navigate(Routes.MisCoches.route)
                },
                onPerfil = {
                    navController.navigate(Routes.Perfil.route)
                }
            )
        }

        composable(Routes.MisCoches.route) {
            MisCochesScreen(
                onAnadirCoche = {},
                onVerCoche = {
                    navController.navigate(Routes.Seguimiento.route)
                },
                onTalleres = {
                    navController.navigate(Routes.Talleres.route)
                },
                onPerfil = {
                    navController.navigate(Routes.Perfil.route)
                }
            )
        }

        composable(Routes.Perfil.route) {
            PerfilScreen(
                onTalleres = {
                    navController.navigate(Routes.Talleres.route)
                },
                onMisCoches = {
                    navController.navigate(Routes.MisCoches.route)
                },
                onPerfil = {},
                onMisCitas = {
                    navController.navigate(Routes.MisCitas.route)
                },
                onCerrarSesion = {
                    navController.navigate(Routes.Login.route){
                        popUpTo(Routes.Talleres.route) {inclusive = true}
                    }
                }
            )
        }

        composable(Routes.MisCitas.route) {
            MisCitasScreen(
                onVolver = {
                    navController.popBackStack()
                },
                onTalleres = {
                    navController.navigate(Routes.Talleres.route)
                },
                onMisCoches = {
                    navController.navigate(Routes.MisCoches.route)
                },
                onPerfil = {
                    navController.navigate(Routes.Perfil.route)
                }
            )
        }

        composable(Routes.Chat.route) {
            ChatTallerScreen(
                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        composable<Routes.FichaTaller> { backStackEntry ->
            val ruta = backStackEntry.toRoute<Routes.FichaTaller>()
            FichaTallerScreen(
                onVolver = {
                    navController.popBackStack()
                },
                onReservarCita = {
                    navController.navigate(Routes.ElegirDia(ruta.tallerId, ruta.nombre))
                }
            )
        }

        composable<Routes.ElegirDia> { backStackEntry ->
            val ruta = backStackEntry.toRoute<Routes.ElegirDia>()
            ElegirDiaScreen(
                onVolver = {
                    navController.popBackStack()
                },
                onVerHoras = { fecha ->
                    navController.navigate(Routes.ElegirHora(ruta.tallerId, ruta.nombre, fecha))
                }
            )
        }

        composable<Routes.ElegirHora> {
            ElegirHoraScreen(
                onVolver = {
                    navController.popBackStack()
                },
                onSolicitarCita = { citaId ->
                    navController.navigate(Routes.CitaSolicitada(citaId)){
                        popUpTo(Routes.Talleres.route)
                    }
                }
            )
        }

        composable<Routes.CitaSolicitada> {
            CitaSolicitadaScreen(
                onVerMisCitas = {
                    navController.navigate(Routes.MisCitas.route)
                },
                onVolverInicio = {
                    navController.navigate(Routes.Talleres.route) {
                        popUpTo(Routes.Talleres.route) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.Seguimiento.route) {
            SeguimientoScreen(
                onVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}
