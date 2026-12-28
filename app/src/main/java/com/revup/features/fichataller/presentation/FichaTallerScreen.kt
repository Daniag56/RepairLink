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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.revup.core.ui.theme.RepairLinkAndroidTheme
import com.revup.features.talleres.data.Taller
import androidx.compose.ui.res.stringResource

@Composable
fun FichaTallerScreen(
    onVolver: () -> Unit,
    onReservarCita: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FichaTallerViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    FichaTallerContent(
        state = state,
        onVolver = onVolver,
        onReservarCita = onReservarCita,
        onReintentar = { viewModel.cargarTaller() },
        modifier = modifier
    )
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun FichaTallerScreenPreview() {
    RepairLinkAndroidTheme {
        FichaTallerContent(
            state = FichaTallerState.Success(
                Taller(
                    id = 1,
                    nombre = "Talleres Hermanos Ruiz",
                    tipo = "Mecánica",
                    direccion = "C/ Ejemplo 12",
                    puntos = 4.9,
                    horario = "L-V 09:00-19:00"
                )
            ),
            onVolver = {},
            onReservarCita = {},
            onReintentar = {}
        )
    }
}

@Composable
fun FichaTallerContent(
    state: FichaTallerState,
    onVolver: () -> Unit,
    onReservarCita: () -> Unit,
    onReintentar: () -> Unit,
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

        when (val estado = state) {
            FichaTallerState.Loading -> {
                CircularProgressIndicator()
            }

            is FichaTallerState.Error -> {
                Text(text = estado.mensaje, fontSize = 16.sp)
                Button(onClick = { onReintentar() }) {
                    Text(stringResource(R.string.comun_reintentar))
                }
            }

            is FichaTallerState.Success -> {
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
                        Text(text = estado.taller.nombre, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text(text = estado.taller.tipo, fontSize = 13.sp)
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
                    Text(text = estado.taller.puntos.toString().replace(".", ","), fontSize = 13.sp)
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_pin),
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(text = estado.taller.direccion, fontSize = 13.sp)
                }

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(stringResource(R.string.ficha_horario), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text(text = estado.taller.horario, fontSize = 13.sp)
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
    }
}
