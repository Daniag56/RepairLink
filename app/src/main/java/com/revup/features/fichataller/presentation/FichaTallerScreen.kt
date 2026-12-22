package com.revup.features.fichataller.presentation

import com.revup.core.ui.theme.RepairLinkColors
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import com.revup.R
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import androidx.compose.ui.res.stringResource

@Composable
fun FichaTallerScreen(
    onVolver: () -> Unit,
    onReservarCita: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FichaTallerViewModel = hiltViewModel()
) {
    FichaTallerContent(
        nombre = viewModel.nombre,
        onVolver = onVolver,
        onReservarCita = onReservarCita,
        modifier = modifier
    )
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun FichaTallerScreenPreview() {
    RepairLinkAndroidTheme {
        FichaTallerContent(
            nombre = "Talleres Hermanos Ruiz",
            onVolver = {},
            onReservarCita = {}
        )
    }
}

@Composable
fun FichaTallerContent(
    nombre: String,
    onVolver: () -> Unit,
    onReservarCita: () -> Unit,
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
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = { onVolver() }) {
                Icon(painter = painterResource(R.drawable.ic_left), contentDescription = null)
            }
            OutlinedButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.ic_star_outline),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_wrench),
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )
            Column {
                Text(text = nombre, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(stringResource(R.string.comun_abierto), fontSize = 13.sp)
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_star),
                contentDescription = null,
                tint = RepairLinkColors.OrangePrimary,
                modifier = Modifier.size(15.dp)
            )
            Text(stringResource(R.string.ficha_valoracion), fontSize = 13.sp)
        }

        Text(stringResource(R.string.comun_servicios), fontSize = 12.sp, fontWeight = FontWeight.Bold)

        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "-15%", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Column {
                    Text(stringResource(R.string.ficha_cambio_aceite), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Text(stringResource(R.string.ficha_oferta), fontSize = 12.sp)
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(stringResource(R.string.ficha_horario), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                FilaHorario(dias = stringResource(R.string.ficha_lunes_viernes), horas = "09:00–14:00 · 16:00–19:00")
                FilaHorario(dias = stringResource(R.string.ficha_sabado), horas = "09:00–14:00")
                FilaHorario(dias = stringResource(R.string.ficha_domingo), horas = stringResource(R.string.ficha_cerrado))
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(stringResource(R.string.ficha_opiniones), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(stringResource(R.string.ficha_ver_todas), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(5) {
                        Icon(
                            painter = painterResource(R.drawable.ic_star),
                            contentDescription = null,
                            tint = RepairLinkColors.OrangePrimary,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
                Text(stringResource(R.string.ficha_opinion), fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.ic_chat),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
            Button(
                onClick = { onReservarCita() },
                modifier = Modifier.weight(1f)
            ) {
                Text(stringResource(R.string.ficha_reservar), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun FilaHorario(
    dias: String,
    horas: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = dias, fontSize = 13.sp)
        Text(text = horas, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    }
}
