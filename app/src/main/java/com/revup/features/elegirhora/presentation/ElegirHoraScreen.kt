package com.revup.features.elegirhora.presentation

import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import com.revup.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import com.revup.features.miscoches.data.Coche
import androidx.compose.ui.res.stringResource

@Composable
fun ElegirHoraScreen(
    onVolver: () -> Unit,
    onSolicitarCita: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ElegirHoraViewModel = hiltViewModel()
) {
    val horaElegida by viewModel.horaElegida.collectAsStateWithLifecycle()
    val motivoElegido by viewModel.motivoElegido.collectAsStateWithLifecycle()
    val coches by viewModel.coches.collectAsStateWithLifecycle()
    val cocheElegido by viewModel.cocheElegido.collectAsStateWithLifecycle()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        if (state is ElegirHoraState.Created) {
            onSolicitarCita()
        }
    }

    val mensajeError = if (state is ElegirHoraState.Error) {
        (state as ElegirHoraState.Error).mensaje
    } else {
        ""
    }

    ElegirHoraContent(
        nombre = viewModel.nombre,
        textoFecha = viewModel.textoFecha,
        filasHoras = viewModel.filasHoras,
        filasMotivos = viewModel.filasMotivos,
        horaElegida = horaElegida,
        motivoElegido = motivoElegido,
        coches = coches,
        cocheElegido = cocheElegido,
        comentarioState = viewModel.comentarioTextFieldState,
        mensajeError = mensajeError,
        enviando = state is ElegirHoraState.Creating,
        onElegirHora = { viewModel.onElegirHora(it) },
        onElegirMotivo = { viewModel.onElegirMotivo(it) },
        onElegirCoche = { viewModel.onElegirCoche(it) },
        onVolver = onVolver,
        onSolicitarCita = { viewModel.onSolicitarCita() },
        modifier = modifier
    )
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun ElegirHoraScreenPreview() {
    RepairLinkAndroidTheme {
        ElegirHoraContent(
            nombre = "Talleres Hermanos Ruiz",
            textoFecha = "18 de Diciembre",
            filasHoras = listOf(
                listOf(
                    HoraUi("09:00", true),
                    HoraUi("09:30", false),
                    HoraUi("10:00", true)
                ),
                listOf(
                    HoraUi("10:30", true),
                    HoraUi("11:00", false),
                    HoraUi("11:30", true)
                )
            ),
            filasMotivos = listOf(
                listOf("Revisión", "Frenos", "Aceite"),
                listOf("Neumáticos", "Otro")
            ),
            horaElegida = "10:30",
            motivoElegido = "Revisión",
            coches = emptyList(),
            cocheElegido = null,
            comentarioState = TextFieldState(),
            mensajeError = "",
            enviando = false,
            onElegirHora = {},
            onElegirMotivo = {},
            onElegirCoche = {},
            onVolver = {},
            onSolicitarCita = {}
        )
    }
}

@Composable
fun ElegirHoraContent(
    nombre: String,
    textoFecha: String,
    filasHoras: List<List<HoraUi>>,
    filasMotivos: List<List<String>>,
    horaElegida: String,
    motivoElegido: String,
    coches: List<Coche>,
    cocheElegido: Coche?,
    comentarioState: TextFieldState,
    mensajeError: String,
    enviando: Boolean,
    onElegirHora: (String) -> Unit,
    onElegirMotivo: (String) -> Unit,
    onElegirCoche: (Coche) -> Unit,
    onVolver: () -> Unit,
    onSolicitarCita: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = { onVolver() }) {
                Icon(painter = painterResource(R.drawable.ic_left), contentDescription = null)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(text = textoFecha, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = nombre, fontSize = 12.sp)
            }
            Text(stringResource(R.string.hora_libres), fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }

        Text(stringResource(R.string.hora_elige), fontSize = 17.sp, fontWeight = FontWeight.Bold)

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            filasHoras.forEach { fila ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    fila.forEach { hora ->
                        BotonHora(
                            hora = hora,
                            elegida = hora.hora == horaElegida,
                            onClick = { onElegirHora(hora.hora) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        Text(stringResource(R.string.hora_motivo), fontSize = 13.sp, fontWeight = FontWeight.Bold)

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            filasMotivos.forEach { fila ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    fila.forEach { motivo ->
                        if (motivo == motivoElegido) {
                            Button(onClick = { onElegirMotivo(motivo) }) { Text(text = motivo) }
                        } else {
                            OutlinedButton(onClick = { onElegirMotivo(motivo) }) { Text(text = motivo) }
                        }
                    }
                }
            }
        }

        Text(stringResource(R.string.comun_vehiculo), fontSize = 13.sp, fontWeight = FontWeight.Bold)
        if (coches.isEmpty()) {
            Text(text = "No tienes coches registrados", fontSize = 14.sp)
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                coches.forEach { coche ->
                    val texto = "${coche.marca} ${coche.modelo} · ${coche.matricula}"
                    if (coche.id == cocheElegido?.id) {
                        Button(onClick = { onElegirCoche(coche) }, modifier = Modifier.fillMaxWidth()) {
                            Text(text = texto)
                        }
                    } else {
                        OutlinedButton(onClick = { onElegirCoche(coche) }, modifier = Modifier.fillMaxWidth()) {
                            Text(text = texto)
                        }
                    }
                }
            }
        }

        Text(stringResource(R.string.hora_comentario), fontSize = 13.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            state = comentarioState,
            placeholder = { Text(stringResource(R.string.hora_comentario_ejemplo), fontSize = 14.sp) },
            lineLimits = TextFieldLineLimits.SingleLine,
            modifier = Modifier.fillMaxWidth()
        )

        if (mensajeError.isNotEmpty()) {
            Text(text = mensajeError, color = Color.Red, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { onSolicitarCita() },
            enabled = !enviando && cocheElegido != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.hora_solicitar, horaElegida), fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun BotonHora(
    hora: HoraUi,
    elegida: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (elegida) {
        Button(onClick = { onClick() }, modifier = modifier) {
            Text(text = hora.hora, fontWeight = FontWeight.Bold)
        }
    } else {
        OutlinedButton(onClick = { onClick() }, enabled = hora.libre, modifier = modifier) {
            Text(text = hora.hora)
        }
    }
}
