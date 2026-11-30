package com.camilo.medidores.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.camilo.medidores.R
import com.camilo.medidores.data.TipoMedidor
import com.camilo.medidores.viewmodel.MedicionesViewModel

// Pantalla 2: formulario para registrar una medición
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioScreen(
    viewModel: MedicionesViewModel,
    alVolver: () -> Unit // evento: vuelve al listado
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.form_title)) },
                navigationIcon = {
                    IconButton(onClick = {
                        viewModel.limpiarFormulario() // descarta lo escrito si se vuelve sin guardar
                        alVolver()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                }
            )
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Campo del valor del medidor. El texto vive en el ViewModel (estado).
            OutlinedTextField(
                value = viewModel.valorTexto,
                onValueChange = { viewModel.valorTexto = it },
                label = { Text(stringResource(R.string.label_meter_value)) },
                isError = viewModel.errorValor,
                supportingText = {
                    if (viewModel.errorValor) Text(stringResource(R.string.error_value))
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Campo de la fecha (viene con la fecha de hoy, pero se puede cambiar)
            OutlinedTextField(
                value = viewModel.fechaTexto,
                onValueChange = { viewModel.fechaTexto = it },
                label = { Text(stringResource(R.string.label_date)) },
                isError = viewModel.errorFecha,
                supportingText = {
                    if (viewModel.errorFecha) Text(stringResource(R.string.error_date))
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Text(stringResource(R.string.label_meter_type))

            // Un botón de opción por cada tipo de medidor (agua, luz, gas)
            TipoMedidor.entries.forEach { tipo ->
                val seleccionado = viewModel.tipoSeleccionado == tipo
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = seleccionado,
                            onClick = { viewModel.tipoSeleccionado = tipo },
                            role = Role.RadioButton
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected = seleccionado, onClick = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        painter = painterResource(tipo.iconoRes),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(tipo.nombreRes))
                }
            }

            // Evento de clic: valida y guarda; al terminar vuelve al listado
            Button(
                onClick = { viewModel.guardar(alVolver) },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(stringResource(R.string.button_register))
            }
        }
    }
}