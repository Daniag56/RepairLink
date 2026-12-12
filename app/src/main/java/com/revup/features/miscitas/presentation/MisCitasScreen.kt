package com.revup.features.miscitas.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.revup.R
import com.revup.core.ui.components.BarraInferior
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MisCitasScreen(
    onVolver: () -> Unit = {},
    onTalleres: () -> Unit,
    onMisCoches: () -> Unit,
    onPerfil: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MisCitasViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MisCitasContent(
        uiState = uiState,
        onVolver = onVolver,
        onTalleres = onTalleres,
        onMisCoches = onMisCoches,
        onPerfil = onPerfil,
        modifier = modifier
    )
}

@Composable
fun MisCitasContent(
    uiState: MisCitasUiState,
    onVolver: () -> Unit,
    onTalleres: () -> Unit,
    onMisCoches: () -> Unit,
    onPerfil: () -> Unit,
    modifier: Modifier = Modifier
) {
    var mostrarProximas by rememberSaveable {
        mutableStateOf(true)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            BarraInferior(
                seleccionada = "Mis coches",
                onTalleres = onTalleres,
                onMisCoches = onMisCoches,
                onPerfil = onPerfil
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .consumeWindowInsets(innerPadding)
                .padding(innerPadding)
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = { onVolver() }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_left),
                        contentDescription = null
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    stringResource(R.string.comun_mis_citas),
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TabCitas(
                        texto = stringResource(R.string.citas_proximas),
                        seleccionada = mostrarProximas,
                        modifier = Modifier.weight(1f),
                        onClick = { mostrarProximas = true }
                    )

                    TabCitas(
                        texto = stringResource(R.string.citas_pasadas),
                        seleccionada = !mostrarProximas,
                        modifier = Modifier.weight(1f),
                        onClick = { mostrarProximas = false }
                    )
                }
            }

            when (uiState) {
                is MisCitasUiState.Initial, is MisCitasUiState.Loading -> {
                    CircularProgressIndicator()
                }

                is MisCitasUiState.Error -> {
                    Text(text = uiState.message)
                }

                is MisCitasUiState.Success -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (mostrarProximas) {
                            items(uiState.proximas, key = { it.id }) { cita ->
                                CitaCard(cita = cita)
                            }
                        } else {
                            items(uiState.pasadas, key = { it.id }) { cita ->
                                CitaCard(cita = cita)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabCitas(
    texto: String,
    seleccionada: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    if (seleccionada) {
        Button(
            onClick = onClick,
            modifier = modifier
        ) {
            Text(text = texto, fontWeight = FontWeight.Bold)
        }
    } else {
        Box(
            modifier = modifier
                .clickable { onClick() }
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = texto, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun CitaCard(
    cita: CitaUi
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Card {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = cita.dia,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = cita.numero,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${cita.hora} · ${cita.taller}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${cita.motivo} · ${cita.coche}",
                    fontSize = 13.sp
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Card {
                        Text(
                            text = cita.estado,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    Button(onClick = { }) {
                        Text(
                            text = cita.accion,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

// Preview

@Preview(
    showBackground = true,
    widthDp = 390,
    heightDp = 844
)
@Composable
fun MisCitasScreenPreview() {
    RepairLinkAndroidTheme {
        MisCitasContent(
            uiState = MisCitasUiState.Success(
                proximas = listOf(
                    CitaUi(
                        id = 1,
                        dia = "JUE",
                        numero = "8",
                        hora = "10:30",
                        taller = "Talleres Hermanos Ruiz",
                        motivo = "Revisión",
                        coche = "Renault Clio 3",
                        estado = "Pendiente de confirmar",
                        accion = "Cancelar"
                    )
                ),
                pasadas = emptyList()
            ),
            onVolver = {},
            onTalleres = {},
            onMisCoches = {},
            onPerfil = {}
        )
    }
}
