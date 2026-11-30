package com.camilo.medidores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.camilo.medidores.navegacion.AppNavigation
import com.camilo.medidores.ui.theme.MedidoresTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Punto de entrada de la interfaz: aplica el tema y muestra la navegación
        setContent {
            MedidoresTheme {
                AppNavigation()
            }
        }
    }
}