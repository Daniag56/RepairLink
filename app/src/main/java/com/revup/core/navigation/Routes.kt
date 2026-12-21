package com.revup.core.navigation


import kotlinx.serialization.Serializable

@Serializable
sealed class Routes(val route: String) {

    @Serializable
    object Login : Routes("login")

    @Serializable
    object Home : Routes("home")

    @Serializable
    object Reparaciones : Routes("reparaciones")

    @Serializable
    object MisCoches : Routes("mis_coches")

    @Serializable
    class FichaTaller(val tallerId: Int, val nombre: String) : Routes("ficha_taller[$tallerId]")

    @Serializable
    class ElegirDia(val tallerId: Int, val nombre: String) : Routes("elegir_dia[$tallerId]")

    @Serializable
    class ElegirHora(val tallerId: Int, val nombre: String,val fecha: String) : Routes("elegir_hora[$tallerId]")

    @Serializable
    class CitaSolicitada(val citaId: Int) : Routes("cita_solicitada[$citaId]")

    @Serializable
    object Seguimiento : Routes("seguimiento")

    @Serializable
    object Talleres : Routes("talleres")

    @Serializable
    object Perfil : Routes("perfil")

    @Serializable
    object InicioSesion : Routes("inicio_sesion")

    @Serializable
    object CrearCuenta : Routes("crear_cuenta")

    @Serializable
    object MisCitas : Routes("mis_citas")

    @Serializable
    object Chat : Routes("chat")
}
