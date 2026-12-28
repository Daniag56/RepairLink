package com.revup.features.elegirdia.presentation

import androidx.compose.foundation.clickable
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import com.revup.core.ui.theme.RepairLinkColors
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
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import com.revup.features.talleres.data.Taller
import androidx.compose.ui.res.stringResource

@Composable
fun ElegirDiaScreen(
    onVolver: () -> Unit,
    onVerHoras: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ElegirDiaViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val semanas by viewModel.semanas.collectAsStateWithLifecycle()
    val textoMes by viewModel.textoMes.collectAsStateWithLifecycle()
    val textoDia by viewModel.textoDia.collectAsStateWithLifecycle()
    val diaElegido by viewModel.diaElegido.collectAsStateWithLifecycle()

    ElegirDiaContent(
        nombre = viewModel.nombre,
        state = state,
        semanas = semanas,
        textoMes = textoMes,
        textoDia = textoDia,
        hayDiaElegido = diaElegido != null,
        onElegirDia = { numero -> viewModel.onElegirDia(numero) },
        onMesAnterior = { viewModel.onMesAnterior() },
        onMesSiguiente = { viewModel.onMesSiguiente() },
        onReintentar = { viewModel.cargarTaller() },
        onVolver = onVolver,
        onVerHoras = { onVerHoras(diaElegido.toString()) },
        modifier = modifier
    )
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun ElegirDiaScreenPreview() {
    RepairLinkAndroidTheme {
        ElegirDiaContent(
            nombre = "Talleres Hermanos Ruiz",
            state = ElegirDiaState.Success(
                Taller(
                    id = 1,
                    nombre = "Talleres Hermanos Ruiz",
                    tipo = "Mecánica",
                    direccion = "C/ Ejemplo 12",
                    puntos = 4.9,
                    horario = "L-V 09:00-19:00"
                )
            ),
            semanas = listOf(
                listOf(
                    DiaUi(0, "Vacío"),
                    DiaUi(0, "Vacío"),
                    DiaUi(0, "Vacío"),
                    DiaUi(1, "No disponible"),
                    DiaUi(2, "No disponible"),
                    DiaUi(3, "No disponible"),
                    DiaUi(4, "No disponible")
                ),
                listOf(
                    DiaUi(5, "No disponible"),
                    DiaUi(6, "Hoy"),
                    DiaUi(7, "Libre"),
                    DiaUi(8, "Seleccionado"),
                    DiaUi(9, "Libre"),
                    DiaUi(10, "Libre"),
                    DiaUi(11, "No disponible")
                )
            ),
            textoMes = "Octubre 2026",
            textoDia = "Día 8 de Octubre",
            hayDiaElegido = true,
            onElegirDia = {},
            onMesAnterior = {},
            onMesSiguiente = {},
            onReintentar = {},
            onVolver = {},
            onVerHoras = {}
        )
    }
}

@Composable
fun ElegirDiaContent(
    nombre: String,
    state: ElegirDiaState,
    semanas: List<List<DiaUi>>,
    textoMes: String,
    textoDia: String,
    hayDiaElegido: Boolean,
    onElegirDia: (Int) -> Unit,
    onMesAnterior: () -> Unit,
    onMesSiguiente: () -> Unit,
    onReintentar: () -> Unit,
    onVolver: () -> Unit,
    onVerHoras: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = { onVolver() }) {
                Icon(painter = painterResource(R.drawable.ic_left), contentDescription = null)
            }
            Text(text = nombre, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        when (val estado = state) {
            ElegirDiaState.Loading -> {
                CircularProgressIndicator()
            }

            is ElegirDiaState.Error -> {
                Text(text = estado.mensaje, fontSize = 16.sp)
                Button(onClick = { onReintentar() }) {
                    Text(stringResource(R.string.comun_reintentar))
                }
            }

            is ElegirDiaState.Success -> {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Card(
                            shape = CircleShape,
                            colors = CardDefaults.cardColors(
                                containerColor = RepairLinkColors.PetrolBlue
                            )
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_wrench),
                                contentDescription = null,
                                tint = RepairLinkColors.White,
                                modifier = Modifier.padding(14.dp).size(24.dp)
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(text = estado.taller.tipo, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_star),
                                    contentDescription = null,
                                    tint = RepairLinkColors.Ink,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(text = estado.taller.puntos.toString().replace(".", ","), fontSize = 13.sp)
                            }
                            Text(text = estado.taller.direccion, fontSize = 13.sp)
                            Text(text = estado.taller.horario, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(stringResource(R.string.dia_elige), fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { onMesAnterior() }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_left),
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(text = textoMes, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                TextButton(onClick = { onMesSiguiente() }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_right),
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row {
                    listOf(stringResource(R.string.dia_lunes), stringResource(R.string.dia_martes), stringResource(R.string.dia_miercoles), stringResource(R.string.dia_jueves), stringResource(R.string.dia_viernes), stringResource(R.string.dia_sabado), stringResource(R.string.dia_domingo)).forEach { letra ->
                        Text(
                            text = letra,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                semanas.forEach { semana ->
                    Row {
                        semana.forEach { dia ->
                            CasillaDia(
                                dia = dia,
                                onElegirDia = onElegirDia,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            LeyendaDia(color = RepairLinkColors.TealSoft, texto = stringResource(R.string.dia_libre))
            LeyendaDia(color = RepairLinkColors.AccentSoft, texto = stringResource(R.string.dia_pocas_horas))
            LeyendaDia(color = RepairLinkColors.Line, texto = stringResource(R.string.dia_completo))
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = textoDia, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Button(
                onClick = { onVerHoras() },
                enabled = hayDiaElegido
            ) {
                Text(stringResource(R.string.dia_ver_horas), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun CasillaDia(
    dia: DiaUi,
    onElegirDia: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val fondo = when (dia.estado) {
        "Libre", "Hoy" -> RepairLinkColors.TealSoft
        "Pocas horas" -> RepairLinkColors.AccentSoft
        "Completo" -> RepairLinkColors.Line
        "Seleccionado" -> RepairLinkColors.PetrolBlue
        else -> Color.Transparent
    }
    val colorTexto = when (dia.estado) {
        "Pocas horas" -> RepairLinkColors.AccentDark
        "Seleccionado" -> RepairLinkColors.White
        "Completo", "No disponible" -> RepairLinkColors.Muted
        else -> RepairLinkColors.Ink
    }

    val sePuedeElegir = dia.estado == "Libre" || dia.estado == "Hoy" || dia.estado == "Seleccionado"

    Text(
        text = if (dia.estado == "Vacío") "" else dia.numero.toString(),
        fontSize = 14.sp,
        color = colorTexto,
        textDecoration = if (dia.estado == "Completo") TextDecoration.LineThrough else TextDecoration.None,
        fontWeight = if (dia.estado == "Seleccionado" || dia.estado == "Hoy") FontWeight.Bold else FontWeight.Normal,
        textAlign = TextAlign.Center,
        modifier = modifier
            .padding(2.dp)
            .background(fondo, RoundedCornerShape(10.dp))
            .clickable(enabled = sePuedeElegir) { onElegirDia(dia.numero) }
            .padding(vertical = 8.dp)
    )
}

@Composable
fun LeyendaDia(
    color: Color,
    texto: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(
            modifier = Modifier
                .size(12.dp)
                .background(color, RoundedCornerShape(4.dp))
        )
        Text(text = texto, fontSize = 12.sp)
    }
}
