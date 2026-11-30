package com.camilo.medidores.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.camilo.medidores.data.AppDatabase
import com.camilo.medidores.data.Medicion
import com.camilo.medidores.data.MedicionRepository
import com.camilo.medidores.data.TipoMedidor
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// ViewModel: guarda el estado de las pantallas y la lógica de presentación.
// Sobrevive a los giros de pantalla, por eso los datos no se pierden.
class MedicionesViewModel(application: Application) : AndroidViewModel(application) {

    // El repositorio se crea con el DAO de la base de datos Room
    private val repositorio = MedicionRepository(
        AppDatabase.obtener(application).medicionDao()
    )

    // ---------- Estado del listado (StateFlow) ----------
    // Convierte el Flow de Room en un StateFlow que la pantalla puede observar.
    // Empieza con una lista vacía y se actualiza sola cuando cambia la base de datos.
    val mediciones: StateFlow<List<Medicion>> = repositorio.mediciones
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // ---------- Estado del formulario (MutableState) ----------
    // Cada "by mutableStateOf" es una variable de estado: al cambiar, Compose redibuja la pantalla.
    var valorTexto by mutableStateOf("")
    var fechaTexto by mutableStateOf(fechaDeHoy())
    var tipoSeleccionado by mutableStateOf(TipoMedidor.AGUA)

    // Indican si hay que mostrar el mensaje de error en cada campo
    var errorValor by mutableStateOf(false)
    var errorFecha by mutableStateOf(false)

    // Valida el formulario y, si está correcto, guarda la medición.
    // alTerminar se ejecuta al finalizar (la pantalla lo usa para volver al listado).
    fun guardar(alTerminar: () -> Unit) {
        // El valor se acepta con coma o punto decimal; si no es número queda en null
        val valor = valorTexto.replace(',', '.').toDoubleOrNull()
        val fechaValida = esFechaValida(fechaTexto)

        errorValor = valor == null
        errorFecha = !fechaValida
        if (valor == null || !fechaValida) return // hay errores: no se guarda

        // Corrutina: Room ejecuta la inserción fuera del hilo principal
        viewModelScope.launch {
            repositorio.guardar(
                Medicion(
                    tipo = tipoSeleccionado.name,
                    valor = valor,
                    fecha = fechaTexto
                )
            )
            limpiarFormulario()
            alTerminar()
        }
    }

    // Deja el formulario como nuevo
    fun limpiarFormulario() {
        valorTexto = ""
        fechaTexto = fechaDeHoy()
        tipoSeleccionado = TipoMedidor.AGUA
        errorValor = false
        errorFecha = false
    }

    // Fecha actual en formato AAAA-MM-DD
    private fun fechaDeHoy(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    // Comprueba que el texto sea una fecha real con el formato AAAA-MM-DD
    private fun esFechaValida(texto: String): Boolean {
        val formato = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        formato.isLenient = false // no acepta fechas imposibles como 2024-13-45
        return try {
            formato.parse(texto) != null && texto.length == 10
        } catch (e: Exception) {
            false
        }
    }
}