package com.camilo.medidores.navegacion

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.camilo.medidores.ui.pantallas.FormularioScreen
import com.camilo.medidores.ui.pantallas.ListaScreen
import com.camilo.medidores.viewmodel.MedicionesViewModel

// Nombres de las rutas (destinos) de la aplicación
object Rutas {
    const val LISTA = "lista"
    const val FORMULARIO = "formulario"
}

@Composable
fun AppNavigation() {
    // El NavController recuerda en qué pantalla está el usuario y permite moverse
    val navController = rememberNavController()

    // Un solo ViewModel compartido por las dos pantallas
    val viewModel: MedicionesViewModel = viewModel()

    // NavHost: define las rutas y qué pantalla se muestra en cada una
    NavHost(navController = navController, startDestination = Rutas.LISTA) {
        composable(Rutas.LISTA) {
            ListaScreen(
                viewModel = viewModel,
                alIrAlFormulario = { navController.navigate(Rutas.FORMULARIO) }
            )
        }
        composable(Rutas.FORMULARIO) {
            FormularioScreen(
                viewModel = viewModel,
                alVolver = { navController.popBackStack() }
            )
        }
    }
}