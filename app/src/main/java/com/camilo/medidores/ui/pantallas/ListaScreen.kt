package com.camilo.medidores.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.camilo.medidores.R
import com.camilo.medidores.data.Medicion
import com.camilo.medidores.viewmodel.MedicionesViewModel
import java.util.Locale

// Pantalla 1: listado de mediciones registradas
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaScreen(
    viewModel: MedicionesViewModel,
    alIrAlFormulario: () -> Unit // evento: se ejecuta al presionar el botón "+"
) {
    // Lee el StateFlow del ViewModel; la pantalla se redibuja cuando la lista cambia
    val mediciones by viewModel.mediciones.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text(stringResource(R.string.list_title)) })
        },
        floatingActionButton = {
            // Evento de clic: navega hacia el formulario
            FloatingActionButton(onClick = alIrAlFormulario) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.add_reading)
                )
            }
        }
    ) { paddingInterno ->
        if (mediciones.isEmpty()) {
            // Mensaje cuando todavía no hay registros
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingInterno),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.empty_list))
            }
        } else {
            // Lista dinámica: solo dibuja las filas visibles en pantalla
            LazyColumn(modifier = Modifier.fillMaxSize().padding(paddingInterno)) {
                items(mediciones, key = { it.id }) { medicion ->
                    FilaMedicion(medicion)
                    HorizontalDivider()
                }
            }
        }
    }
}

// Una fila del listado: ícono del tipo, nombre, valor y fecha
@Composable
private fun FilaMedicion(medicion: Medicion) {
    val tipo = medicion.tipoMedidor()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            painter = painterResource(tipo.iconoRes),
            contentDescription = null, // el nombre del tipo ya se lee en el texto de al lado
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = stringResource(tipo.nombreRes).uppercase(),
            modifier = Modifier.weight(1f)
        )
        Text(
            text = String.format(Locale.getDefault(), "%,.2f", medicion.valor),
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
        Text(
            text = medicion.fecha,
            modifier = Modifier.weight(1.2f),
            textAlign = TextAlign.End
        )
    }
}